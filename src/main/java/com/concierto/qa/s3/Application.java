package com.concierto.qa.s3;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/**
 * Minimal Java SE monolith for MOD-8032 Scenario S3 (containerized, block M-Container-Mono).
 */
public final class Application {

  private static final int DEFAULT_PORT = 8080;

  public static void main(String[] args) throws IOException {
    int port = parsePort(args);
    HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
    server.createContext("/", Application::handleRoot);
    server.createContext("/health", Application::handleHealth);
    server.setExecutor(null);
    server.start();
    System.out.println("Listening on port " + port);
  }

  private static void handleRoot(HttpExchange exchange) throws IOException {
    writeText(exchange, 200, "Concierto QA S3 - containerized plain Java SE");
  }

  private static void handleHealth(HttpExchange exchange) throws IOException {
    writeText(exchange, 200, "ok");
  }

  private static void writeText(HttpExchange exchange, int status, String body) throws IOException {
    byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
    exchange.getResponseHeaders().add("Content-Type", "text/plain; charset=utf-8");
    exchange.sendResponseHeaders(status, bytes.length);
    try (OutputStream out = exchange.getResponseBody()) {
      out.write(bytes);
    }
  }

  private static int parsePort(String[] args) {
    if (args.length > 0) {
      try {
        return Integer.parseInt(args[0]);
      } catch (NumberFormatException ignored) {
        // use default
      }
    }
    return DEFAULT_PORT;
  }

  private Application() {
  }
}