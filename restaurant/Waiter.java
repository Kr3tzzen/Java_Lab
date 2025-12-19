package restaurant;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Waiter extends Thread {

    private static final AtomicInteger COUNTER = new AtomicInteger();
    private final BlockingQueue<Order> kitchenQueue;
    private final String[] menu = {"Burger", "Pizza", "Salad"};

    public Waiter(String name, BlockingQueue<Order> kitchenQueue) {
        super(name);
        this.kitchenQueue = kitchenQueue;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Order order = takeOrder();
                kitchenQueue.put(order);
                log("Отправил заказ #" + order.getId());

                order.getReadySignal().get();
                log("Доставил заказ #" + order.getId());
            }
        } catch (Exception e) {
            interrupt();
        }
    }

    private Order takeOrder() {
        int id = COUNTER.incrementAndGet();
        String dish = menu[id % menu.length];
        Statistics.orderAccepted();
        log("Принял заказ #" + id + " (" + dish + ")");
        return new Order(id, dish);
    }

    private synchronized void log(String msg) {
        System.out.println("[" + getName() + "] " + msg);
    }
}
