package org.jmeter.jmeter.prometheus;

import io.prometheus.client.exporter.HTTPServer;

import java.io.IOException;

public class PrometheusServer {

    private static HTTPServer server;

    public static void start(int port) {

        if (server != null) {
            return; // already started
        }

        try {
            server = new HTTPServer(port);

            System.out.println("====================================");
            System.out.println("Prometheus metrics server started");
            System.out.println("http://localhost:" + port + "/metrics");
            System.out.println("====================================");

        } catch (IOException e) {
            throw new RuntimeException("Failed to start Prometheus HTTP server", e);
        }
    }

    public static void stop() {

        if (server != null) {
            server.stop();
            server = null;

            System.out.println("Prometheus metrics server stopped");
        }
    }
}
