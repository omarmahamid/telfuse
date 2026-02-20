package io.telfuse;

import io.opentelemetry.api.GlobalOpenTelemetry;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.Tracer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class TelfuseApplication {

    private static final Logger LOGGER = LoggerFactory.getLogger(TelfuseApplication.class);
    private static final Tracer TRACER = GlobalOpenTelemetry.getTracer("io.telfuse.bootstrap");

    private TelfuseApplication() {
    }

    public static void main(String[] args) {
        Span span = TRACER.spanBuilder("telfuse.bootstrap").startSpan();
        try {
            LOGGER.info("Telfuse tracing infrastructure is ready.");
        } finally {
            span.end();
        }
    }
}
