package dev.kalebers.traces;

import org.springframework.stereotype.Component;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

@Component public class TelemetryFileLoader {
  /** Loads simple CSV rows after work titles have passed WorkEventSanitizer. */
  public List<String[]> loadCsv(Path file) throws IOException { return Files.readAllLines(file).stream().skip(1).map(line -> line.split(",",-1)).toList(); }
  public List<String> loadJsonLines(Path file) throws IOException { return Files.readAllLines(file).stream().filter(line -> !line.isBlank()).toList(); }
}
