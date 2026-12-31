create table if not exists telemetry_span (id varchar(64) primary key, service varchar(64), month varchar(7), week int, title varchar(255), start_ms bigint, duration_minutes int, energy int, tags varchar(1000));
create index if not exists idx_telemetry_month on telemetry_span(month);
-- Snowflake-compatible analytical examples:
-- select date_part('quarter', to_date(month||'-01')) quarter, count(*) throughput from telemetry_span group by 1 order by 1;
-- select percentile_cont(0.95) within group (order by duration_minutes) p95_focus_duration from telemetry_span;
-- select week, count(*) context_switches from telemetry_span where tags like '%context-switch%' group by week order by 2 desc;
