package restaurant;

import java.util.Map;
import java.util.concurrent.*;

public class Kitchen {

    private final ExecutorService chefs;
    private final BlockingQueue<Order> queue;

    private static final Map<String, Integer> COOK_TIME = Map.of(
            "Burger", 2000,
            "Pizza", 3000,
            "Salad", 1000
    );

    public Kitchen(int chefCount, BlockingQueue<Order> queue) {
        this.chefs = Executors.newFixedThreadPool(chefCount);
        this.queue = queue;
    }

    public void start() {
        Thread dispatcher = new Thread(() -> {
            try {
                while (true) {
                    Order order = queue.take(); // FIFO
                    chefs.submit(() -> cook(order));
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        dispatcher.start();
    }

    private void cook(Order order) {
        try {
            int time = COOK_TIME.getOrDefault(order.getDish(), 1500);
            log("Повар готовит заказ #" + order.getId());
            Thread.sleep(time);
            log("Повар завершил заказ #" + order.getId());

            long waitTime = System.currentTimeMillis() - order.getCreatedAt();
            Statistics.orderCooked(waitTime);

            order.getReadySignal().complete(order);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private synchronized void log(String msg) {
        System.out.println(msg);
    }
}
