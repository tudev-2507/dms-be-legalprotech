# LegalProtech DMS backend — recovered source

This project was reconstructed on 2026-08-18 from the exact Spring Boot JAR deployed for `dms-be` on the VPS.

## What is included

- 235 decompiled Java source files under `src/main/java`.
- The embedded Maven `pom.xml` and `pom.properties` from the deployed JAR.
- Application resources embedded in the JAR under `src/main/resources`.
- SQL files that were present beside the deployed JAR.
- The only original Java source file still present on the VPS, preserved separately under `recovered-original-vps`.

## Provenance

- Deployed artifact: `be-0.0.1-SNAPSHOT.jar`
- SHA-256: `4b63638fdb1d2134c4f198a4a1930fdc17bfa8b39c34e426ca5146480e051655`
- Recovery tool: CFR 0.152
- Application classes found in the JAR: 355

## Important limitations

This is recovered/decompiled source, not the original Git repository. Comments, original local-variable names, formatting, tests, Git history, and files that were never packaged into the JAR cannot be recovered from bytecode.

The deployed JAR itself is valid and is the runtime source of truth. A Maven compile check of the recovered project still reports decompiler type-inference/cast artifacts in several files. Those errors are limitations of source reconstruction and do not mean the deployed JAR is broken. The first invalid Java syntax produced by CFR in `JpaUserRepositoryImpl` was repaired, but a full manual reconstruction has not been claimed.

Before rebuilding or sharing this project, review all `application-*.yaml` and `.properties` files for environment-specific configuration or secrets.
