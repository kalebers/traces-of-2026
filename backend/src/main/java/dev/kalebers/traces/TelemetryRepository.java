package dev.kalebers.traces;

import java.util.List;

public interface TelemetryRepository { List<TelemetrySpan> findAll(); List<TelemetrySpan> findByMonth(String month); }
