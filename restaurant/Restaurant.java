package restaurant;

import java.util.concurrent.*;

public class Restaurant {

    public static void main(String[] args) {
        BlockingQueue<Order> kitchenQueue = new ArrayBlockingQueue<>(5);

        Kitchen kitchen = new Kitchen(3, kitchenQueue);
        kitchen.start();

        new Waiter("Официант-1", kitchenQueue).start();
        new Waiter("Официант-2", kitchenQueue).start();

        Executors.newSingleThreadScheduledExecutor()
                .scheduleAtFixedRate(Statistics::print, 5, 5, TimeUnit.SECONDS);
    }
}
