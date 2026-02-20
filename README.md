# telfuse

Java tracing platform bootstrap inspired by Opik.

## Current scope

- Maven infrastructure with Java 17 baseline
- OpenTelemetry dependencies (API, SDK, OTLP exporter)
- Logging setup via SLF4J + Logback
- Starter app entry point and smoke test

## Run locally

```bash
mvn test
mvn -q exec:java -Dexec.mainClass=io.telfuse.TelfuseApplication
```

## Next milestones

- Define trace ingestion API (HTTP/gRPC)
- Persist spans and metadata
- Build query and visualization layers
