package com.concierto.qa.s3;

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
