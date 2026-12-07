package com.concierto.qa.s3.web;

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
