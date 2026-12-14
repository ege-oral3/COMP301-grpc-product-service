
package com.example.product.repository;

import com.example.product.Product;
import java.util.List;
import java.util.Optional;

public class ProductRepository {

    private final List<Product> products = List.of(
            createProduct(1, "Laptop", "Gaming laptop", 1200.0, true, "Electronics", 4.5f),
            createProduct(2, "Phone", "Smartphone", 800.0, true, "Electronics", 4.7f),
            createProduct(3, "Java Book", "Java programming book", 45.0, true, "Books", 4.8f),
            createProduct(4, "Desk Lamp", "LED desk lamp", 30.0, false, "Home", 4.2f),
            createProduct(5, "Backpack", "Laptop backpack", 60.0, true, "Accessories", 4.4f),
            createProduct(6, "Headphones", "Wireless headphones", 150.0, false, "Electronics", 4.6f),
            createProduct(7, "Coffee Maker", "Automatic coffee maker", 90.0, true, "Home", 4.3f)
    );

    private Product createProduct(int id, String name,
                                  String description, double price,
                                  boolean available, String category,
                                  float rating) {
        return Product.newBuilder()
                .setProductId(id)
                .setName(name)
                .setDescription(description)
                .setPrice(price)
                .setAvailable(available)
                .setCategory(category)
                .setRating(rating)
                .build();
    }

    public Optional<Product> findById(int productId) {
        return products.stream()
                .filter(product -> product.getProductId() == productId)
                .findFirst();
    }

    public List<Product> findAll() {
        return products;
    }

    public List<Product> findAvailable() {
        return products.stream()
                .filter(Product::getAvailable)
                .toList();
    }
}
