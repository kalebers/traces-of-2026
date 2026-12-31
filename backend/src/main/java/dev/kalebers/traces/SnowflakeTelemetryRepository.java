package dev.kalebers.traces;
import org.springframework.context.annotation.Profile; import org.springframework.jdbc.core.JdbcTemplate; import org.springframework.stereotype.Repository; import java.util.List;
@Repository @Profile("snowflake") public class SnowflakeTelemetryRepository implements TelemetryRepository {
 private final JdbcTemplate jdbc; public SnowflakeTelemetryRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
 private List<TelemetrySpan> query(String sql,Object... args){return jdbc.query(sql,args,(r,n)->new TelemetrySpan(r.getString("id"),r.getString("service"),r.getString("month"),r.getInt("week"),r.getString("title"),r.getLong("start_ms"),r.getInt("duration_minutes"),r.getInt("energy"),r.getString("tags")));}
 public List<TelemetrySpan> findAll(){return query("select id,service,month,week,title,start_ms,duration_minutes,energy,tags from telemetry_span order by month,week");}
 public List<TelemetrySpan> findByMonth(String month){return query("select id,service,month,week,title,start_ms,duration_minutes,energy,tags from telemetry_span where month = ? order by week",month);}
}
