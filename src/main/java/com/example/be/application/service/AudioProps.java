/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Component
 */
package com.example.be.application.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AudioProps {
    @Value(value="${app.audio.storage-dir:./uploads/audio}")
    public String storageDir;
    @Value(value="${app.audio.max-mb:500}")
    public int maxMb;
    @Value(value="${app.audio.ffmpeg-bin:ffmpeg}")
    public String ffmpegBin;
    @Value(value="${app.audio.whisper-bin:C:\\\\whisper-cpp\\\\whisper-cli.exe}")
    public String whisperBin;
    @Value(value="${app.audio.whisper-model:C:\\\\whisper-cpp\\\\models\\\\ggml-small-q5_1.bin}")
    public String whisperModel;
    @Value(value="${app.audio.whisper-threads:4}")
    public int whisperThreads;
    @Value(value="${app.audio.whisper-lang:vi}")
    public String whisperLang;
    @Value(value="${app.audio.ollama-url:http://127.0.0.1:11434}")
    public String ollamaUrl;
    @Value(value="${app.audio.ollama-model:qwen2.5:3b}")
    public String ollamaModel;
    @Value(value="${app.audio.chunk-sec:120}")
    public int chunkSec;
    @Value(value="${app.audio.silence-db:-30dB}")
    public String silenceDb;
    @Value(value="${app.audio.min-speech:0.04}")
    public double minSpeech;
}

