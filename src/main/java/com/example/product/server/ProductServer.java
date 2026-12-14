
package com.example.product.server;

import com.example.product.repository.ProductRepository;
import io.grpc.Server;
import io.grpc.ServerBuilder;

public class ProductServer {

    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {

        ProductRepository repository = new ProductRepository();

        ProductServiceImpl service = new ProductServiceImpl(repository);

        Server server = ServerBuilder.forPort(PORT)
                .addService(service)
                .build()
                .start();

        System.out.println("gRPC Product Server started on port " + PORT);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Server shutting down...");
            server.shutdown();
        }));

        server.awaitTermination();
    }
}

