from pathlib import Path

root = Path(__file__).resolve().parents[1] / "src" / "main" / "java" / "com" / "concierto" / "qa" / "s3"


def write_domain_models():
    (root / "domain").mkdir(parents=True, exist_ok=True)
    for i in range(1, 41):
        cls = f"BusinessRecord{i:02d}"
        content = f"""package com.concierto.qa.s3.domain;

import java.time.Instant;
import java.util.Objects;

public final class {cls} {{
  private final long id;
  private final String code;
  private final String title;
  private final String summary;
  private final int priority;
  private final double amount;
  private final boolean active;
  private final Instant createdAt;
  private final Instant updatedAt;

  public {cls}(long id, String code, String title, String summary,
      int priority, double amount, boolean active, Instant createdAt, Instant updatedAt) {{
    this.id = id;
    this.code = code;
    this.title = title;
    this.summary = summary;
    this.priority = priority;
    this.amount = amount;
    this.active = active;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }}

  public long id() {{ return id; }}
  public String code() {{ return code; }}
  public String title() {{ return title; }}
  public String summary() {{ return summary; }}
  public int priority() {{ return priority; }}
  public double amount() {{ return amount; }}
  public boolean active() {{ return active; }}
  public Instant createdAt() {{ return createdAt; }}
  public Instant updatedAt() {{ return updatedAt; }}

  public {cls} withTitle(String newTitle) {{
    return new {cls}(id, code, newTitle, summary, priority, amount, active, createdAt, Instant.now());
  }}

  public {cls} withAmount(double newAmount) {{
    return new {cls}(id, code, title, summary, priority, newAmount, active, createdAt, Instant.now());
  }}

  public double weightedScore() {{
    double base = amount * (active ? 1.15 : 0.85);
    return base + (priority * 3.7) - (id % 11);
  }}

  @Override
  public boolean equals(Object o) {{
    if (this == o) return true;
    if (!(o instanceof {cls} other)) return false;
    return id == other.id && Objects.equals(code, other.code);
  }}

  @Override
  public int hashCode() {{ return Objects.hash(id, code); }}

  @Override
  public String toString() {{
    return "{cls}{{" + "id=" + id + ", code='" + code + "', title='" + title + "'}}";
  }}
}}
"""
        (root / "domain" / f"{cls}.java").write_text(content, encoding="utf-8")


def write_services():
    (root / "service").mkdir(parents=True, exist_ok=True)
    for s in range(1, 16):
        cls = f"AnalyticsService{s:02d}"
        record = f"BusinessRecord{s:02d}"
        methods = []
        for m in range(1, 31):
            methods.append(
                f"""
  public double calculateMetric{m:02d}(long seed, double input, int factor) {{
    double rolling = input;
    for (int step = 0; step < 8; step++) {{
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }}
    return Math.round(rolling * 1000.0) / 1000.0;
  }}

  public String buildReport{m:02d}(long id, String prefix) {{
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S{s}-M{m}-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {{
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }}
    return buffer.toString();
  }}"""
            )
        content = f"""package com.concierto.qa.s3.service;

import com.concierto.qa.s3.domain.{record};
import java.time.Instant;
import java.util.*;

public final class {cls} {{
  private final Map<Long, {record}> cache = new HashMap<>();

  public {cls}() {{
    seed();
  }}

  private void seed() {{
    Instant now = Instant.now();
    for (long i = 1; i <= 120; i++) {{
      cache.put(i, new {record}(i, "BR-{s}-" + i, "Title " + i,
          "Generated seed record " + i, (int) (i % 7), i * 1.75, i % 3 != 0, now, now));
    }}
  }}

  public Collection<{record}> listAll() {{
    return Collections.unmodifiableCollection(cache.values());
  }}

  public Optional<{record}> find(long id) {{
    return Optional.ofNullable(cache.get(id));
  }}

  public {record} save({record} record) {{
    cache.put(record.id(), record);
    return record;
  }}

  public boolean delete(long id) {{
    return cache.remove(id) != null;
  }}

  public long countActive() {{
    long total = 0;
    for ({record} r : cache.values()) {{
      if (r.active()) total++;
    }}
    return total;
  }}

  public double totalWeighted() {{
    double sum = 0;
    for ({record} record : cache.values()) {{
      sum += record.weightedScore();
    }}
    return sum;
  }}
{''.join(methods)}
}}
"""
        (root / "service" / f"{cls}.java").write_text(content, encoding="utf-8")


def write_web_and_app():
    (root / "web").mkdir(parents=True, exist_ok=True)
    (root / "Application.java").write_text(
        """package com.concierto.qa.s3;

import com.concierto.qa.s3.service.AnalyticsService01;
import com.concierto.qa.s3.web.ApiDispatcher;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public final class Application {
  public static void main(String[] args) throws IOException {
    int port = 8080;
    if (args.length > 0) {
      port = Integer.parseInt(args[0]);
    }
    AnalyticsService01 core = new AnalyticsService01();
    ApiDispatcher dispatcher = new ApiDispatcher(core);
    HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
    server.createContext("/", dispatcher);
    server.setExecutor(null);
    server.start();
    System.out.println("QA S3 containerized app started on port " + port);
  }
}
""",
        encoding="utf-8",
    )
    (root / "web" / "ApiDispatcher.java").write_text(
        """package com.concierto.qa.s3.web;

import com.concierto.qa.s3.service.AnalyticsService01;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public final class ApiDispatcher implements HttpHandler {
  private final AnalyticsService01 core;

  public ApiDispatcher(AnalyticsService01 core) {
    this.core = core;
  }

  @Override
  public void handle(HttpExchange exchange) throws IOException {
    String path = exchange.getRequestURI().getPath();
    if ("/health".equals(path)) {
      write(exchange, 200, "ok");
      return;
    }
    if ("/metrics".equals(path)) {
      write(exchange, 200, "active=" + core.countActive() + ";weighted=" + core.totalWeighted());
      return;
    }
    if (path.startsWith("/report/")) {
      String idPart = path.substring("/report/".length());
      long id = Long.parseLong(idPart);
      write(exchange, 200, core.buildReport01(id, "HTTP"));
      return;
    }
    write(exchange, 200, "Concierto QA S3 - records=" + core.listAll().size());
  }

  private static void write(HttpExchange exchange, int status, String body) throws IOException {
    byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
    exchange.getResponseHeaders().add("Content-Type", "text/plain; charset=utf-8");
    exchange.sendResponseHeaders(status, bytes.length);
    try (OutputStream out = exchange.getResponseBody()) {
      out.write(bytes);
    }
  }
}
""",
        encoding="utf-8",
    )


def main():
    write_domain_models()
    write_services()
    write_web_and_app()
    java_files = list(root.rglob("*.java"))
    loc = sum(sum(1 for _ in open(p, encoding="utf-8")) for p in java_files)
    print(f"Generated {len(java_files)} Java files, ~{loc} LOC")


if __name__ == "__main__":
    main()