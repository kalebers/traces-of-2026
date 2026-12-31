package dev.kalebers.traces;

import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.List;

@Service public class SolanaVerificationService {
  public String hash(List<TelemetrySpan> spans) { try { var md=MessageDigest.getInstance("SHA-256"); var canonical=spans.stream().map(s -> String.join("|",s.id(),s.service(),s.month(),Integer.toString(s.week()),s.title(),Integer.toString(s.durationMinutes()),Integer.toString(s.energy()),s.tags())).sorted().collect(java.util.stream.Collectors.joining("\n")); return HexFormat.of().formatHex(md.digest(canonical.getBytes(StandardCharsets.UTF_8))); } catch(Exception e){ throw new IllegalStateException(e); } }
  public boolean verify(String month, String expected, TelemetryRepository repo) { return hash(repo.findByMonth(month)).equalsIgnoreCase(expected); }
}
