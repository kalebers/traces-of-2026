package dev.kalebers.traces;

import org.springframework.stereotype.Component;
import java.util.Set;
import java.util.regex.Pattern;

@Component public class WorkEventSanitizer {
  private static final Pattern SENSITIVE = Pattern.compile("(?i)(https?://|www\\.|[\\w.+-]+@[\\w.-]+\\.[a-z]{2,}|(?:10|127|192\\.168|172\\.(?:1[6-9]|2\\d|3[01]))\\.\\d+\\.\\d+|password|secret|token|internal|prod(?:uction)?)");
  private static final Set<String> ALLOWED = Set.of("Shipped event-driven payment service","Solved distributed deadlock","Optimized Kafka consumer throughput");
  public String sanitize(String value) { if (value == null || SENSITIVE.matcher(value).find()) throw new IllegalArgumentException("Sensitive work event rejected"); if (!ALLOWED.contains(value)) throw new IllegalArgumentException("Work events must use an approved abstract milestone"); return value; }
}
