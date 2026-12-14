package com.example.product.repository;

import com.example.product.Product;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 * <p>
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    private final Map<Integer, Product> products = new LinkedHashMap<>();

    public ProductRepository() {
        addProduct(Product.newBuilder()
                .setProductId(1)
                .setName("Wireless Noise-Cancelling Headphones")
                .setDescription("Over-ear Bluetooth headphones with active noise cancellation")
                .setPrice(249.99)
                .setAvailable(true)
                .setCategory("Electronics")
                .setRating(4.7f)
                .build());
        addProduct(Product.newBuilder()
                .setProductId(2)
                .setName("Mechanical Gaming Keyboard")
                .setDescription("Compact RGB mechanical keyboard with tactile switches")
                .setPrice(129.50)
                .setAvailable(false)
                .setCategory("Electronics")
                .setRating(4.5f)
                .build());
        addProduct(Product.newBuilder()
                .setProductId(3)
                .setName("Designing Data-Intensive Applications")
                .setDescription("Comprehensive guide to reliable, scalable and maintainable systems")
                .setPrice(45.00)
                .setAvailable(true)
                .setCategory("Books")
                .setRating(4.9f)
                .build());
        addProduct(Product.newBuilder()
                .setProductId(4)
                .setName("Clean Architecture")
                .setDescription("A craftsman's guide to software structure and design")
                .setPrice(38.90)
                .setAvailable(true)
                .setCategory("Books")
                .setRating(4.6f)
                .build());
        addProduct(Product.newBuilder()
                .setProductId(5)
                .setName("Smart LED Desk Lamp")
                .setDescription("Dimmable LED desk lamp with adjustable color temperature")
                .setPrice(59.99)
                .setAvailable(true)
                .setCategory("Home")
                .setRating(4.4f)
                .build());
        addProduct(Product.newBuilder()
                .setProductId(6)
                .setName("Ceramic Pour-Over Coffee Set")
                .setDescription("Handcrafted ceramic dripper and matching glass carafe")
                .setPrice(42.00)
                .setAvailable(false)
                .setCategory("Home")
                .setRating(4.3f)
                .build());
        addProduct(Product.newBuilder()
                .setProductId(7)
                .setName("USB-C Multiport Hub")
                .setDescription("7-in-1 aluminum adapter with HDMI, USB 3.0 and power delivery")
                .setPrice(34.99)
                .setAvailable(true)
                .setCategory("Accessories")
                .setRating(4.5f)
                .build());
        addProduct(Product.newBuilder()
                .setProductId(8)
                .setName("Leather Laptop Sleeve")
                .setDescription("Padded protective sleeve suitable for 14-inch laptops")
                .setPrice(49.50)
                .setAvailable(true)
                .setCategory("Accessories")
                .setRating(4.8f)
                .build());
    }

    private void addProduct(Product product) {
        products.put(product.getProductId(), product);
    }

    public Optional<com.example.product.Product> findById(int productId) {
        return Optional.ofNullable(products.get(productId));
    }

    public List<com.example.product.Product> findAll() {
        return List.copyOf(products.values());
    }

    public List<com.example.product.Product> findAvailable() {
        return products.values().stream()
                .filter(Product::getAvailable)
                .toList();
    }
}
