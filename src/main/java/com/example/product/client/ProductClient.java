
package com.example.product.client;

import com.example.product.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {

        ManagedChannel channel = ManagedChannelBuilder
                .forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        ProductServiceGrpc.ProductServiceBlockingStub stub =
                ProductServiceGrpc.newBlockingStub(channel);

        try {

            // 1. GetProduct
            System.out.println("\n--- GetProduct ---");

            for (int id = 1; id <= 3; id++) {
                Product product = stub.getProduct(
                        ProductRequest.newBuilder()
                                .setProductId(id)
                                .build());

                printProduct(product);
            }

            // 2. GetAvailableProducts
            System.out.println("\n--- Available Products ---");

            ProductListResponse response =
                    stub.getAvailableProducts(
                            ProductListRequest.getDefaultInstance());

            for (Product product : response.getProductsList()) {
                printProduct(product);
            }

            // 3. NOT_FOUND test
            System.out.println("\n--- NOT_FOUND Test ---");

            try {
                stub.getProduct(
                        ProductRequest.newBuilder()
                                .setProductId(999)
                                .build());
            } catch (StatusRuntimeException e) {
                System.out.println("Error: " +
                        e.getStatus().getCode());
            }

            // 4. Deadline test
            System.out.println("\n--- Deadline Test ---");

            try {
                Product product = stub
                        .withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getProduct(
                                ProductRequest.newBuilder()
                                        .setProductId(1)
                                        .build());

                printProduct(product);

            } catch (StatusRuntimeException e) {
                System.out.println("Deadline status: " +
                        e.getStatus().getCode());
            }

            // 5. Server Streaming
            System.out.println("\n--- Stream Products ---");

            Iterator<Product> products =
                    stub.streamProducts(
                            ProductListRequest.getDefaultInstance());

            while (products.hasNext()) {
                printProduct(products.next());
            }

            // 6. Serialization
            System.out.println("\n--- Serialization Test ---");

            ProductRequest request = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();

            byte[] data = request.toByteArray();

            System.out.print("Hex: ");

            for (byte value : data) {
                System.out.printf("%02X ", value & 0xFF);
            }

            System.out.println();

            ProductRequest decoded =
                    ProductRequest.parseFrom(data);

            System.out.println("Decoded ID: " +
                    decoded.getProductId());

        } finally {
            channel.shutdown();

            if (!channel.awaitTermination(5, TimeUnit.SECONDS)) {
                channel.shutdownNow();
            }
        }
    }

    private static void printProduct(Product product) {
        System.out.println(
                "ID: " + product.getProductId()
                        + " | Name: " + product.getName()
                        + " | Description: " + product.getDescription()
                        + " | Price: " + product.getPrice()
                        + " | Available: " + product.getAvailable()
                        + " | Category: " + product.getCategory()
                        + " | Rating: " + product.getRating()
        );
    }
}
