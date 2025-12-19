package restaurant;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class Statistics {

    private static final AtomicInteger accepted = new AtomicInteger();
    private static final AtomicInteger cooked = new AtomicInteger();
    private static final AtomicLong totalWaitTime = new AtomicLong();

    public static void orderAccepted() {
        accepted.incrementAndGet();
    }

    public static void orderCooked(long waitTime) {
        cooked.incrementAndGet();
        totalWaitTime.addAndGet(waitTime);
    }

    public static void print() {
        int cookedCount = cooked.get();
        long avg = cookedCount == 0 ? 0 : totalWaitTime.get() / cookedCount;

        System.out.println("===== СТАТИСТИКА =====");
        System.out.println("Принято заказов: " + accepted.get());
        System.out.println("Приготовлено: " + cookedCount);
        System.out.println("Среднее ожидание: " + avg + " ms");
        System.out.println("======================");
    }
}
