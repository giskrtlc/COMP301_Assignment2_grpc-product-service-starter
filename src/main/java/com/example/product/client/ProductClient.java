package com.example.product.client;

import com.example.product.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/**
 * TODO: Connect to localhost:9090 using a ManagedChannel and generated stub(s).
 * Implement the unary calls, NOT_FOUND handling, a two-second deadline,
 * server-streaming consumption and graceful channel shutdown.
 */
public class ProductClient {

    public static final String HOST = "localhost";
    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        ManagedChannel channel = ManagedChannelBuilder.forAddress(HOST, PORT)
                .usePlaintext()
                .build();

        try {
            ProductServiceGrpc.ProductServiceBlockingStub blockingStub =
                    ProductServiceGrpc.newBlockingStub(channel);

            // Task 4.1 - Unary RPC calls: GetProduct for at least three existing product IDs
            System.out.println("=== Task 4.1: GetProduct (Unary RPC) ===");
            int[] existingIds = {1, 3, 5};
            for (int id : existingIds) {
                Product product = blockingStub.getProduct(
                        ProductRequest.newBuilder().setProductId(id).build());
                printProduct(product);
            }

            // Task 4.1 - Unary RPC call: GetAvailableProducts
            System.out.println("\n=== Task 4.1: GetAvailableProducts (Unary RPC) ===");
            ProductListResponse availableResponse = blockingStub.getAvailableProducts(
                    ProductListRequest.newBuilder().build());
            for (Product product : availableResponse.getProductsList()) {
                printProduct(product);
            }

            // Task 4.2 - Error handling: NOT_FOUND for unknown product ID
            System.out.println("\n=== Task 4.2: Error Handling (NOT_FOUND) ===");
            int unknownId = 999;
            try {
                blockingStub.getProduct(ProductRequest.newBuilder().setProductId(unknownId).build());
                System.out.println("Unexpectedly found product with ID: " + unknownId);
            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.NOT_FOUND) {
                    System.out.println("Verified gRPC status NOT_FOUND: " + e.getStatus().getDescription());
                } else {
                    System.out.println("Unexpected gRPC status: " + e.getStatus());
                }
            }

            // Task 4.3 - Deadline: 2-second deadline configuration and DEADLINE_EXCEEDED handling
            System.out.println("\n=== Task 4.3: Deadline (2 seconds) ===");
            try {
                ProductListResponse deadlineResponse = blockingStub
                        .withDeadlineAfter(2, TimeUnit.SECONDS)
                        .getAvailableProducts(ProductListRequest.newBuilder().build());
                System.out.println("Call succeeded within 2-second deadline. Available products count: "
                        + deadlineResponse.getProductsCount());
            } catch (StatusRuntimeException e) {
                if (e.getStatus().getCode() == Status.Code.DEADLINE_EXCEEDED) {
                    System.out.println("Handled DEADLINE_EXCEEDED: " + e.getStatus().getDescription());
                } else {
                    System.out.println("Call failed with status: " + e.getStatus());
                }
            }

            // Task 4.4 - Server streaming: StreamProducts
            System.out.println("\n=== Task 4.4: StreamProducts (Server Streaming) ===");
            try {
                Iterator<Product> streamedProducts = blockingStub.streamProducts(
                        ProductListRequest.newBuilder().build());
                while (streamedProducts.hasNext()) {
                    Product product = streamedProducts.next();
                    System.out.print("[Streamed] ");
                    printProduct(product);
                }
            } catch (StatusRuntimeException e) {
                System.out.println("Stream failed with status: " + e.getStatus());
            }

            // Task 5.1 - Protobuf serialization and deserialization
            System.out.println("\n=== Task 5.1: Protobuf Serialization & Deserialization ===");
            ProductRequest request = ProductRequest.newBuilder()
                    .setProductId(150)
                    .build();
            byte[] data = request.toByteArray();
            System.out.print("Serialized bytes (hex): ");
            for (byte value : data) {
                System.out.printf("%02X ", value & 0xFF);
            }
            System.out.println();

            ProductRequest decoded = ProductRequest.parseFrom(data);
            System.out.println("Decoded productId: " + decoded.getProductId()
                    + " (matches 150: " + (decoded.getProductId() == 150) + ")");
        } finally {
            channel.shutdown();
            if (!channel.awaitTermination(5, TimeUnit.SECONDS)) {
                channel.shutdownNow();
            }
        }
    }

    private static void printProduct(Product product) {
        System.out.printf("ID=%d | Name=%s | Category=%s | Price=%.2f | Available=%s | Rating=%.1f | Description=%s%n",
                product.getProductId(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getAvailable(),
                product.getRating(),
                product.getDescription());
    }
}
