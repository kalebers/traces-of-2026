package dev.kalebers.traces;

import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository @Profile("!snowflake")
public class LocalTelemetryRepository implements TelemetryRepository {
  private final List<TelemetrySpan> spans = new ArrayList<>();
  public LocalTelemetryRepository() { seed(); }
  private void seed() {
    String[][] rows = {
      {"service-work-java","2026-01","2","Shipped event-driven payment service","120","78","delivery,abstracted"},{"service-msc-cybersec","2026-02","7","Ran cross-dataset generalization benchmark","180","88","research,gan"},{"service-github-oss","2026-03","11","Published defensive telemetry toolkit release","95","64","oss,release"},{"service-life-hobbies","2026-04","16","Completed coastal bike route and photo walk","210","72","biking,photography"},{"service-work-java","2026-05","20","Optimized Kafka consumer throughput","135","81","delivery,performance"},{"service-msc-cybersec","2026-06","24","Read papers on multi-GAN domain adaptation","160","76","research,papers"},{"service-github-oss","2026-07","29","Merged reproducibility improvements","110","69","oss,commits"},{"service-life-hobbies","2026-08","33","Recorded a guitar arrangement","90","58","guitar"},{"service-work-java","2026-09","37","Solved distributed deadlock","145","91","delivery,reliability"},{"service-msc-cybersec","2026-10","42","Compared cross-dataset benchmark drift","190","86","research,drift"},{"service-github-oss","2026-11","47","Triaged public issues and shipped patch release","125","66","oss,release"},{"service-life-hobbies","2026-12","51","Finished year-end ride and reading list","240","74","biking,books"}
    };
    for (int i=0;i<rows.length;i++) spans.add(new TelemetrySpan("span-%02d".formatted(i+1),rows[i][0],rows[i][1],Integer.parseInt(rows[i][2]),rows[i][3],0,Integer.parseInt(rows[i][4]),Integer.parseInt(rows[i][5]),rows[i][6]));
  }
  public List<TelemetrySpan> findAll(){ return List.copyOf(spans); }
  public List<TelemetrySpan> findByMonth(String month){ return spans.stream().filter(s -> s.month().equals(month)).toList(); }
}
