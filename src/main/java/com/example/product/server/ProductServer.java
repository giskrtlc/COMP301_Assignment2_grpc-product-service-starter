package com.example.product.server;

import com.example.product.repository.ProductRepository;
import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.util.concurrent.TimeUnit;

/**
 * TODO: Create and start the gRPC server on port 9090.
 */
public class ProductServer {

    public static final int PORT = 9090;

    public static void main(String[] args) throws Exception {
        ProductRepository repository = new ProductRepository();
        ProductServiceImpl service = new ProductServiceImpl(repository);

        Server server = ServerBuilder.forPort(PORT)
                .addService(service)
                .build()
                .start();

        System.out.println("ProductServer started on localhost:" + PORT);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Shutting down ProductServer...");
            try {
                server.shutdown().awaitTermination(5, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                server.shutdownNow();
            }
            System.out.println("ProductServer stopped.");
        }));

        server.awaitTermination();
    }
}
