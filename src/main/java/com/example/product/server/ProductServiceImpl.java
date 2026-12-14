
package com.example.product.server;

import com.example.product.Product;
import com.example.product.ProductRequest;
import com.example.product.ProductListRequest;
import com.example.product.ProductListResponse;
import com.example.product.ProductServiceGrpc;
import com.example.product.repository.ProductRepository;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;

public class ProductServiceImpl
        extends ProductServiceGrpc.ProductServiceImplBase {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public void getProduct(
            ProductRequest request,
            StreamObserver<Product> responseObserver) {
        if (Boolean.getBoolean("deadline.test")
                && request.getProductId() == 1) {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                responseObserver.onError(
                        Status.CANCELLED.asRuntimeException());
                return;
            }
        }

        repository.findById(request.getProductId())
                .ifPresentOrElse(product -> {
                    responseObserver.onNext(product);
                    responseObserver.onCompleted();
                }, () -> responseObserver.onError(
                        Status.NOT_FOUND
                                .withDescription("Product not found")
                                .asRuntimeException()));
    }

    @Override
    public void getAvailableProducts(
            ProductListRequest request,
            StreamObserver<ProductListResponse> responseObserver) {

        ProductListResponse response =
                ProductListResponse.newBuilder()
                        .addAllProducts(repository.findAvailable())
                        .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void streamProducts(
            ProductListRequest request,
            StreamObserver<Product> responseObserver) {

        try {
            for (Product product : repository.findAvailable()) {
                responseObserver.onNext(product);
            }

            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(
                    Status.INTERNAL
                            .withDescription(e.getMessage())
                            .asRuntimeException());
        }
    }
}

