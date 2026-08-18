/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.docx4j.openpackaging.packages.WordprocessingMLPackage
 *  org.docx4j.openpackaging.parts.WordprocessingML.MainDocumentPart
 *  org.springframework.scheduling.annotation.Scheduled
 *  org.springframework.stereotype.Service
 */
package com.example.be.application.service;

import com.example.be.application.service.AudioProps;
import com.example.be.domain.entity.AudioJob;
import com.example.be.domain.repository.AudioJobRepository;
import java.io.File;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.docx4j.openpackaging.parts.WordprocessingML.MainDocumentPart;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class AudioWorker {
    private final AudioJobRepository repo;
    private final AudioProps p;
    private final AtomicBoolean busy = new AtomicBoolean(false);
    private String whisperHelp = null;
    private static final String[] HALLUCINATION = new String[]{"ghi\u1ec1n m\u00ec g\u00f5", "ghien mi go", "subscribe cho k\u00eanh", "\u0111\u0103ng k\u00fd k\u00eanh", "dang ky kenh", "h\u00e3y subscribe", "nh\u1ea5n chu\u00f4ng", "like v\u00e0 \u0111\u0103ng k\u00fd", "c\u1ea3m \u01a1n c\u00e1c b\u1ea1n \u0111\u00e3 theo d\u00f5i", "c\u1ea3m \u01a1n c\u00e1c b\u1ea1n \u0111\u00e3 l\u1eafng nghe", "c\u1ea3m \u01a1n \u0111\u00e3 theo d\u00f5i", "h\u1eb9n g\u1eb7p l\u1ea1i c\u00e1c b\u1ea1n", "trong video ti\u1ebfp theo", "video h\u1ea5p d\u1eabn", "\u0111\u1ec3 kh\u00f4ng b\u1ecf l\u1ee1 nh\u1eefng video", "\u1ee7ng h\u1ed9 k\u00eanh"};

    public AudioWorker(AudioJobRepository repo, AudioProps p) {
        this.repo = repo;
        this.p = p;
    }

    @Scheduled(fixedDelay=5000L, initialDelay=8000L)
    public void tick() {
        if (!this.busy.compareAndSet(false, true)) {
            return;
        }
        try {
            AudioJob job = this.repo.findFirstQueued().orElse(null);
            if (job == null) {
                return;
            }
            job.setStatus("preprocessing");
            job.setProgress(2);
            job.setMessage("\u0110ang chu\u1ea9n b\u1ecb x\u1eed l\u00fd");
            this.repo.save(job);
            this.process(job);
        }
        catch (Exception exception) {
        }
        finally {
            this.busy.set(false);
        }
    }

    private void update(AudioJob j, String status, int progress, String msg) {
        if (status != null) {
            j.setStatus(status);
        }
        j.setProgress(progress);
        j.setMessage(msg);
        this.repo.save(j);
    }

    private void process(AudioJob job) {
        String audioPath = job.getAudioPath();
        if (audioPath == null || !new File(audioPath).exists()) {
            this.update(job, "failed", 0, "Kh\u00f4ng t\u00ecm th\u1ea5y file audio.");
            return;
        }
        File dir = new File(audioPath).getParentFile();
        try {
            Analysis analysis;
            int chunkLen = this.p.chunkSec;
            int duration = this.audioDuration(audioPath);
            if (duration <= 0) {
                throw new RuntimeException("Kh\u00f4ng \u0111\u1ecdc \u0111\u01b0\u1ee3c th\u1eddi l\u01b0\u1ee3ng audio (file h\u1ecfng ho\u1eb7c \u0111\u1ecbnh d\u1ea1ng l\u1ea1).");
            }
            int nChunks = Math.max(1, (int)Math.ceil((double)duration / (double)chunkLen));
            job.setDurationSec(duration);
            this.update(job, "preprocessing", 4, "Th\u1eddi l\u01b0\u1ee3ng " + AudioWorker.hms(duration) + " \u2014 chia " + nChunks + " \u0111o\u1ea1n");
            File chunksDir = new File(dir, "chunks");
            chunksDir.mkdirs();
            ArrayList<double[]> segTimes = new ArrayList<double[]>();
            ArrayList<String> segTexts = new ArrayList<String>();
            String prevKey = null;
            for (int i = 0; i < nChunks; ++i) {
                int startSec = i * chunkLen;
                File chunk = new File(chunksDir, "chunk_" + i + ".wav");
                int progress = 5 + (int)Math.floor((double)i / (double)nChunks * 78.0);
                this.update(job, "transcribing", progress, "Nh\u1eadn d\u1ea1ng \u0111o\u1ea1n " + (i + 1) + "/" + nChunks + " (m\u1ed1c " + AudioWorker.tslabel(startSec) + ")");
                int actualLen = Math.min(chunkLen, Math.max(1, duration - startSec));
                this.extractChunk(audioPath, startSec, chunkLen, chunk.getAbsolutePath());
                double ratio = this.chunkSpeechRatio(chunk.getAbsolutePath(), actualLen);
                if (ratio < this.p.minSpeech) {
                    chunk.delete();
                    continue;
                }
                ArrayList<double[]> segS = new ArrayList<double[]>();
                ArrayList<String> segT = new ArrayList<String>();
                this.whisperSrt(chunk.getAbsolutePath(), segS, segT);
                for (int k = 0; k < segT.size(); ++k) {
                    String key;
                    String text = ((String)segT.get(k)).trim();
                    if (text.isEmpty() || this.isHallucination(text) || (key = text.toLowerCase(Locale.ROOT)).equals(prevKey)) continue;
                    prevKey = key;
                    segTimes.add(new double[]{(double)startSec + ((double[])segS.get(k))[0]});
                    segTexts.add(text);
                }
                chunk.delete();
            }
            chunksDir.delete();
            StringBuilder tsBuf = new StringBuilder();
            StringBuilder plainBuf = new StringBuilder();
            for (int i = 0; i < segTexts.size(); ++i) {
                int sec = (int)Math.floor(((double[])segTimes.get(i))[0]);
                tsBuf.append(AudioWorker.tslabel(sec)).append(' ').append((String)segTexts.get(i)).append('\n');
                if (plainBuf.length() > 0) {
                    plainBuf.append(' ');
                }
                plainBuf.append((String)segTexts.get(i));
            }
            String transcriptTs = tsBuf.toString().trim();
            String transcriptPlain = plainBuf.toString().trim();
            File transcriptFile = new File(dir, "transcript.txt");
            Files.write(transcriptFile.toPath(), transcriptTs.getBytes(StandardCharsets.UTF_8), new OpenOption[0]);
            job.setTranscriptPath(transcriptFile.getAbsolutePath());
            if (transcriptPlain.isEmpty()) {
                this.update(job, "analyzing", 90, "Kh\u00f4ng ph\u00e1t hi\u1ec7n gi\u1ecdng n\u00f3i \u2014 xu\u1ea5t file Word...");
                analysis = new Analysis();
                analysis.summary = "Kh\u00f4ng ph\u00e1t hi\u1ec7n gi\u1ecdng n\u00f3i trong file ghi \u00e2m (to\u00e0n b\u1ed9 l\u00e0 kho\u1ea3ng l\u1eb7ng ho\u1eb7c t\u1ea1p \u00e2m).";
            } else {
                this.update(job, "analyzing", 85, "\u0110\u00e3 c\u00f3 transcript (" + segTexts.size() + " \u0111o\u1ea1n). \u0110ang g\u1ecdi AI tr\u00edch vi\u1ec7c c\u1ea7n l\u00e0m...");
                analysis = this.ollamaExtract(transcriptPlain, job.getMeetingTitle());
                this.update(job, "analyzing", 93, "\u0110ang xu\u1ea5t file Word...");
            }
            File docx = new File(dir, "result.docx");
            this.buildDocx(job, transcriptTs, analysis, docx.getAbsolutePath());
            job.setDocxPath(docx.getAbsolutePath());
            job.setTasksCount(analysis.tasks.size());
            job.setDecisionsCount(analysis.decisions.size());
            this.update(job, "done", 100, "Ho\u00e0n t\u1ea5t. " + analysis.tasks.size() + " vi\u1ec7c c\u1ea7n l\u00e0m, " + analysis.decisions.size() + " quy\u1ebft \u0111\u1ecbnh.");
        }
        catch (Exception e) {
            this.update(job, "failed", job.getProgress() != null ? job.getProgress() : 0, "L\u1ed7i: " + e.getMessage());
        }
    }

    private CmdResult runCmd(List<String> args) {
        CmdResult r = new CmdResult();
        try {
            File outF = File.createTempFile("a2t_o", ".log");
            File errF = File.createTempFile("a2t_e", ".log");
            ProcessBuilder pb = new ProcessBuilder(args);
            pb.redirectOutput(outF);
            pb.redirectError(errF);
            Process proc = pb.start();
            r.code = proc.waitFor();
            r.out = new String(Files.readAllBytes(outF.toPath()), StandardCharsets.UTF_8);
            r.err = new String(Files.readAllBytes(errF.toPath()), StandardCharsets.UTF_8);
            outF.delete();
            errF.delete();
        }
        catch (Exception e) {
            r.code = -1;
            r.out = "";
            r.err = String.valueOf(e.getMessage());
        }
        return r;
    }

    private int audioDuration(String path) {
        CmdResult r = this.runCmd(List.of(this.p.ffmpegBin, "-i", path));
        String blob = r.err + "\n" + r.out;
        Matcher m = Pattern.compile("Duration:\\s*(\\d+):(\\d+):(\\d+)").matcher(blob);
        if (m.find()) {
            return Integer.parseInt(m.group(1)) * 3600 + Integer.parseInt(m.group(2)) * 60 + Integer.parseInt(m.group(3));
        }
        return 0;
    }

    private void extractChunk(String src, int startSec, int lenSec, String outFile) {
        CmdResult r = this.runCmd(List.of(this.p.ffmpegBin, "-y", "-ss", String.valueOf(startSec), "-t", String.valueOf(lenSec), "-i", src, "-ar", "16000", "-ac", "1", "-c:a", "pcm_s16le", outFile));
        if (r.code != 0) {
            throw new RuntimeException("ffmpeg l\u1ed7i (start=" + startSec + "s): " + AudioWorker.tail(r.err.isEmpty() ? r.out : r.err, 400));
        }
    }

    private boolean whisperSupports(String flag) {
        if (this.whisperHelp == null) {
            CmdResult r = this.runCmd(List.of(this.p.whisperBin, "--help"));
            this.whisperHelp = (r.out == null ? "" : r.out) + "\n" + (r.err == null ? "" : r.err);
        }
        return this.whisperHelp.toLowerCase(Locale.ROOT).contains(flag.toLowerCase(Locale.ROOT));
    }

    private void whisperSrt(String wav, List<double[]> outStarts, List<String> outTexts) {
        String base = wav.replaceAll("(?i)\\.wav$", "");
        ArrayList<String> argv = new ArrayList<String>(List.of(this.p.whisperBin, "-m", this.p.whisperModel, "-f", wav, "-l", this.p.whisperLang, "-t", String.valueOf(this.p.whisperThreads), "-osrt", "-of", base));
        if (this.whisperSupports("--max-context")) {
            argv.add("-mc");
            argv.add("0");
        }
        if (this.whisperSupports("--no-speech-thold")) {
            argv.add("--no-speech-thold");
            argv.add("0.6");
        }
        if (this.whisperSupports("--entropy-thold")) {
            argv.add("--entropy-thold");
            argv.add("2.4");
        }
        if (this.whisperSupports("--suppress-nst")) {
            argv.add("--suppress-nst");
        }
        CmdResult r = this.runCmd(argv);
        if (r.code != 0) {
            throw new RuntimeException("whisper l\u1ed7i: " + AudioWorker.tail(r.err.isEmpty() ? r.out : r.err, 400));
        }
        File srt = new File(base + ".srt");
        if (!srt.isFile()) {
            return;
        }
        try {
            this.parseSrt(new String(Files.readAllBytes(srt.toPath()), StandardCharsets.UTF_8), outStarts, outTexts);
        }
        catch (Exception exception) {
            // empty catch block
        }
        srt.delete();
    }

    private void parseSrt(String s, List<double[]> outStarts, List<String> outTexts) {
        String[] blocks = s.trim().split("\\r?\\n\\r?\\n");
        Pattern tp = Pattern.compile("(\\d\\d):(\\d\\d):(\\d\\d)[,.](\\d+)\\s*-->");
        for (String b : blocks) {
            Matcher m = tp.matcher(b);
            if (!m.find()) continue;
            double start = (double)(Integer.parseInt(m.group(1)) * 3600 + Integer.parseInt(m.group(2)) * 60 + Integer.parseInt(m.group(3))) + (double)Integer.parseInt(m.group(4)) / 1000.0;
            String[] lines = b.trim().split("\\r?\\n");
            StringBuilder txt = new StringBuilder();
            for (int i = 2; i < lines.length; ++i) {
                if (txt.length() > 0) {
                    txt.append(' ');
                }
                txt.append(lines[i].trim());
            }
            String text = txt.toString().trim();
            if (text.isEmpty()) continue;
            outStarts.add(new double[]{start});
            outTexts.add(text);
        }
    }

    private double chunkSpeechRatio(String wav, double chunkDur) {
        if (chunkDur <= 0.0) {
            return 1.0;
        }
        CmdResult r = this.runCmd(List.of(this.p.ffmpegBin, "-i", wav, "-af", "silencedetect=noise=" + this.p.silenceDb + ":d=0.5", "-f", "null", "-"));
        String log = (r.err == null ? "" : r.err) + "\n" + (r.out == null ? "" : r.out);
        double totalSilence = 0.0;
        Matcher m = Pattern.compile("silence_duration:\\s*([0-9.]+)").matcher(log);
        while (m.find()) {
            totalSilence += Double.parseDouble(m.group(1));
        }
        double speech = chunkDur - totalSilence;
        if (speech < 0.0) {
            speech = 0.0;
        }
        return speech / chunkDur;
    }

    private boolean isHallucination(String text) {
        String t = text.toLowerCase(Locale.ROOT).trim();
        if (t.isEmpty()) {
            return true;
        }
        for (String n : HALLUCINATION) {
            if (!t.contains(n)) continue;
            return true;
        }
        return false;
    }

    private Analysis ollamaExtract(String transcript, String meetingTitle) {
        Analysis a = new Analysis();
        int maxChars = 60000;
        boolean truncated = transcript.length() > maxChars;
        String excerpt = truncated ? transcript.substring(0, maxChars) : transcript;
        String system = "B\u1ea1n l\u00e0 tr\u1ee3 l\u00fd ph\u00e1p l\u00fd. \u0110\u1ecdc transcript cu\u1ed9c h\u1ecdp ti\u1ebfng Vi\u1ec7t v\u00e0 tr\u00edch xu\u1ea5t:\\n1) T\u00f3m t\u1eaft n\u1ed9i dung ch\u00ednh (5-10 c\u00e2u).\\n2) Danh s\u00e1ch C\u00c1C VI\u1ec6C C\u1ea6N L\u00c0M, m\u1ed7i vi\u1ec7c 1 d\u00f2ng b\u1eaft \u0111\u1ea7u b\u1eb1ng '-'. Ghi r\u00f5 ai l\u00e0m, deadline n\u1ebfu c\u00f3.\\n3) Quy\u1ebft \u0111\u1ecbnh quan tr\u1ecdng \u0111\u00e3 th\u1ed1ng nh\u1ea5t, m\u1ed7i m\u1ee5c 1 d\u00f2ng b\u1eaft \u0111\u1ea7u '-'.\\nTr\u1ea3 l\u1eddi ti\u1ebfng Vi\u1ec7t theo \u0111\u00fang format:\\n## T\u00d3M T\u1eaeT\\n<\u0111o\u1ea1n v\u0103n>\\n## VI\u1ec6C C\u1ea6N L\u00c0M\\n- ...\\n## QUY\u1ebeT \u0110\u1ecaNH\\n- ...";
        String userMsg = "Ti\u00eau \u0111\u1ec1 cu\u1ed9c h\u1ecdp: " + meetingTitle + "\\n\\nTranscript:\\n" + excerpt + (truncated ? "\\n\\n[Transcript \u0111\u00e3 c\u1eaft ng\u1eafn do gi\u1edbi h\u1ea1n ng\u1eef c\u1ea3nh]" : "");
        String payload = "{\"model\":" + AudioWorker.jstr(this.p.ollamaModel) + ",\"prompt\":" + AudioWorker.jstr(userMsg) + ",\"system\":" + AudioWorker.jstr(system) + ",\"stream\":false,\"options\":{\"temperature\":0.2,\"num_ctx\":16384}}";
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest req = HttpRequest.newBuilder().uri(URI.create(this.p.ollamaUrl.replaceAll("/+$", "") + "/api/generate")).timeout(Duration.ofMinutes(30L)).header("Content-Type", "application/json").POST(HttpRequest.BodyPublishers.ofString(payload, StandardCharsets.UTF_8)).build();
            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
            String text = AudioWorker.extractJsonField(res.body(), "response");
            this.parseAnalysis(text, a);
        }
        catch (Exception e) {
            throw new RuntimeException("Ollama l\u1ed7i: " + e.getMessage());
        }
        return a;
    }

    private void parseAnalysis(String text, Analysis a) {
        String section = null;
        for (String line : text.split("\\r\\n|\\r|\\n")) {
            Matcher m;
            String t = line.trim();
            if (t.matches("(?iu)^##\\s*T\u00d3M T\u1eaeT.*")) {
                section = "sum";
                continue;
            }
            if (t.matches("(?iu)^##\\s*VI\u1ec6C C\u1ea6N L\u00c0M.*")) {
                section = "tasks";
                continue;
            }
            if (t.matches("(?iu)^##\\s*QUY\u1ebeT \u0110\u1ecaNH.*")) {
                section = "dec";
                continue;
            }
            if ("sum".equals(section) && !t.isEmpty()) {
                a.summary = a.summary + (a.summary.isEmpty() ? "" : "\n") + t;
                continue;
            }
            if ("tasks".equals(section)) {
                m = Pattern.compile("^[-\u2022]\\s*(.+)").matcher(t);
                if (!m.find()) continue;
                a.tasks.add(m.group(1).trim());
                continue;
            }
            if (!"dec".equals(section) || !(m = Pattern.compile("^[-\u2022]\\s*(.+)").matcher(t)).find()) continue;
            a.decisions.add(m.group(1).trim());
        }
    }

    private void buildDocx(AudioJob job, String transcriptTs, Analysis a, String outPath) throws Exception {
        WordprocessingMLPackage pkg = WordprocessingMLPackage.createPackage();
        MainDocumentPart main = pkg.getMainDocumentPart();
        main.addStyledParagraphOfText("Title", "BI\u00caN B\u1ea2N CU\u1ed8C H\u1eccP");
        main.addParagraphOfText("Ti\u00eau \u0111\u1ec1: " + AudioWorker.nz(job.getMeetingTitle()));
        main.addParagraphOfText("Ng\u00e0y h\u1ecdp: " + AudioWorker.nz(job.getMeetingDate()));
        if (job.getParticipants() != null && !job.getParticipants().isBlank()) {
            main.addParagraphOfText("Tham gia: " + job.getParticipants());
        }
        main.addParagraphOfText("Ng\u01b0\u1eddi t\u1ea3i l\u00ean: " + AudioWorker.nz(job.getUserName()));
        main.addParagraphOfText("Th\u1eddi l\u01b0\u1ee3ng: " + AudioWorker.hms(job.getDurationSec() != null ? job.getDurationSec() : 0));
        main.addParagraphOfText("");
        main.addStyledParagraphOfText("Heading1", "T\u00f3m t\u1eaft n\u1ed9i dung");
        main.addParagraphOfText(!a.summary.isEmpty() ? a.summary : "(AI ch\u01b0a tr\u00edch xu\u1ea5t \u0111\u01b0\u1ee3c \u2014 xem transcript b\u00ean d\u01b0\u1edbi.)");
        main.addParagraphOfText("");
        main.addStyledParagraphOfText("Heading1", "Vi\u1ec7c c\u1ea7n l\u00e0m");
        if (!a.tasks.isEmpty()) {
            for (String t : a.tasks) {
                main.addParagraphOfText("\u2022 " + t);
            }
        } else {
            main.addParagraphOfText("(Kh\u00f4ng tr\u00edch xu\u1ea5t \u0111\u01b0\u1ee3c \u2014 xem transcript.)");
        }
        main.addParagraphOfText("");
        if (!a.decisions.isEmpty()) {
            main.addStyledParagraphOfText("Heading1", "Quy\u1ebft \u0111\u1ecbnh \u0111\u00e3 th\u1ed1ng nh\u1ea5t");
            for (String t : a.decisions) {
                main.addParagraphOfText("\u2022 " + t);
            }
            main.addParagraphOfText("");
        }
        main.addStyledParagraphOfText("Heading1", "Transcript \u0111\u1ea7y \u0111\u1ee7 (k\u00e8m m\u1ed1c th\u1eddi gian)");
        for (String line : transcriptTs.split("\\r?\\n")) {
            String l = line.trim();
            if (l.isEmpty()) continue;
            main.addParagraphOfText(l);
        }
        pkg.save(new File(outPath));
    }

    private static String hms(int sec) {
        return String.format("%02d:%02d:%02d", sec / 3600, sec % 3600 / 60, sec % 60);
    }

    private static String tslabel(int sec) {
        return String.format("[%02d:%02d:%02d]", sec / 3600, sec % 3600 / 60, sec % 60);
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String tail(String s, int n) {
        if (s == null) {
            return "";
        }
        return (s = s.trim()).length() <= n ? s : s.substring(s.length() - n);
    }

    private static String jstr(String s) {
        StringBuilder b = new StringBuilder("\"");
        block7: for (char c : s.toCharArray()) {
            switch (c) {
                case '\"': {
                    b.append("\\\"");
                    continue block7;
                }
                case '\\': {
                    b.append("\\\\");
                    continue block7;
                }
                case '\n': {
                    b.append("\\n");
                    continue block7;
                }
                case '\r': {
                    b.append("\\r");
                    continue block7;
                }
                case '\t': {
                    b.append("\\t");
                    continue block7;
                }
                default: {
                    if (c < ' ') {
                        b.append(String.format("\\u%04x", c));
                        continue block7;
                    }
                    b.append(c);
                }
            }
        }
        return b.append("\"").toString();
    }

    private static String extractJsonField(String json, String field) {
        if (json == null) {
            return "";
        }
        Matcher m = Pattern.compile("\"" + field + "\"\\s*:\\s*\"").matcher(json);
        if (!m.find()) {
            return "";
        }
        int i = m.end();
        StringBuilder b = new StringBuilder();
        while (i < json.length()) {
            char c = json.charAt(i);
            if (c == '\\' && i + 1 < json.length()) {
                char n = json.charAt(i + 1);
                switch (n) {
                    case 'n': {
                        b.append('\n');
                        break;
                    }
                    case 'r': {
                        b.append('\r');
                        break;
                    }
                    case 't': {
                        b.append('\t');
                        break;
                    }
                    case '\"': {
                        b.append('\"');
                        break;
                    }
                    case '\\': {
                        b.append('\\');
                        break;
                    }
                    case '/': {
                        b.append('/');
                        break;
                    }
                    case 'u': {
                        if (i + 5 >= json.length()) break;
                        b.append((char)Integer.parseInt(json.substring(i + 2, i + 6), 16));
                        i += 4;
                        break;
                    }
                    default: {
                        b.append(n);
                    }
                }
                i += 2;
                continue;
            }
            if (c == '\"') break;
            b.append(c);
            ++i;
        }
        return b.toString();
    }

    static class Analysis {
        String summary = "";
        List<String> tasks = new ArrayList<String>();
        List<String> decisions = new ArrayList<String>();

        Analysis() {
        }
    }

    private static class CmdResult {
        int code;
        String out;
        String err;

        private CmdResult() {
        }
    }
}

