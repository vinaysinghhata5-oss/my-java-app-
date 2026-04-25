package com.example;

import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets; //test

public class App {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/", exchange -> {
            String response = "Hello from Jenkins + Docker + Maven!";
            byte[] bytes = response.getBytes(StandardCharsets.UTF_8); // ✅ correct bytes
            exchange.sendResponseHeaders(200, bytes.length);           // ✅ correct length
            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        });

        server.createContext("/health", exchange -> {
            String response = "OK";
            byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        });

        server.start();
        System.out.println("=============================");
        System.out.println(" Server started on port 8080");
        System.out.println(" http://localhost:9090");
        System.out.println("=============================");
    }

    public static int add(int a, int b) {
        return a + b;
    }
}
