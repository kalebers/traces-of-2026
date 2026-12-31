package dev.kalebers.traces;

public record TelemetrySpan(String id, String service, String month, int week, String title, long startMs, int durationMinutes, int energy, String tags) {}
