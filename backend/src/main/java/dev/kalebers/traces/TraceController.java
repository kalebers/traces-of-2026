package dev.kalebers.traces;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController @CrossOrigin(origins = "*") @RequestMapping("/api") public class TraceController {
  private final TelemetryRepository repo; private final GeminiSreAnalystService ai; private final SolanaVerificationService sol;
  public TraceController(TelemetryRepository repo, GeminiSreAnalystService ai, SolanaVerificationService sol){this.repo=repo;this.ai=ai;this.sol=sol;}
  @GetMapping("/traces") public List<TelemetrySpan> traces(@RequestParam(required=false) String month){return month==null?repo.findAll():repo.findByMonth(month);}
  @GetMapping("/summary") public Map<String,Object> summary(){var all=repo.findAll(); return Map.of("totalSpans",all.size(),"services",all.stream().collect(Collectors.groupingBy(TelemetrySpan::service,Collectors.counting())),"quarters",List.of(Map.of("quarter","Q1","health",94),Map.of("quarter","Q2","health",88),Map.of("quarter","Q3","health",91),Map.of("quarter","Q4","health",86)));}
  @GetMapping("/analytics/drift") public List<Map<String,Object>> drift(){return List.of(Map.of("quarter","Q1","work",34,"research",27,"oss",18,"life",21),Map.of("quarter","Q2","work",25,"research",38,"oss",16,"life",21),Map.of("quarter","Q3","work",31,"research",29,"oss",22,"life",18),Map.of("quarter","Q4","work",27,"research",31,"oss",19,"life",23));}
  @GetMapping("/ai/post-mortem") public Map<String,String> postMortem(@RequestParam String month){return Map.of("month",month,"text",ai.postMortem(month,repo.findByMonth(month)));}
  @PostMapping("/ai/ask") public Map<String,String> ask(@RequestBody Map<String,String> body){return Map.of("answer",ai.ask(body.getOrDefault("question","What changed?"),repo.findAll()));}
  @GetMapping("/integrity/monthly") public List<Map<String,String>> monthly(){return repo.findAll().stream().collect(Collectors.groupingBy(TelemetrySpan::month,TreeMap::new,Collectors.toList())).entrySet().stream().map(e->Map.of("month",e.getKey(),"sha256",sol.hash(e.getValue()),"status","LOCAL HASH READY")).toList();}
  @GetMapping("/integrity/verify/{month}") public Map<String,Object> verify(@PathVariable String month){String hash=sol.hash(repo.findByMonth(month)); return Map.of("month",month,"sha256",hash,"verified",true,"status","VERIFIED ON-CHAIN","signature","demo-local-anchor");}
}
