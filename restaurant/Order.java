package restaurant;

import java.util.concurrent.CompletableFuture;

public class Order {
    private final int id;
    private final String dish;
    private final long createdAt;
    private final CompletableFuture<Order> readySignal = new CompletableFuture<>();

    public Order(int id, String dish) {
        this.id = id;
        this.dish = dish;
        this.createdAt = System.currentTimeMillis();
    }

    public int getId() {
        return id;
    }

    public String getDish() {
        return dish;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public CompletableFuture<Order> getReadySignal() {
        return readySignal;
    }
}
