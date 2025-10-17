package Prac_06.observer;

import java.util.*;
import java.util.concurrent.*;

public class StockExchange implements ISubject {
    private final Map<String, CopyOnWriteArrayList<IObserver>> subscribers = new ConcurrentHashMap<>();
    private final Map<String, Double> stockPrices = new ConcurrentHashMap<>();
    private final ConcurrentMap<IObserver, Integer> notifyCount = new ConcurrentHashMap<>();
    private final ExecutorService executor = Executors.newCachedThreadPool();
    private final ConcurrentLinkedQueue<Future<?>> pending = new ConcurrentLinkedQueue<>();

    public void register(String stock, IObserver observer) {
        subscribers.computeIfAbsent(stock, k -> new CopyOnWriteArrayList<>()).addIfAbsent(observer);
        System.out.println(observer + " подписан на " + stock);
    }

    public void unregister(String stock, IObserver observer) {
        List<IObserver> list = subscribers.get(stock);
        if (list != null) list.remove(observer);
        System.out.println(observer + " отписан от " + stock);
    }

    public void publishPrice(String stock, double price) {
        stockPrices.put(stock, price);
        List<IObserver> list = subscribers.get(stock);
        if (list == null || list.isEmpty()) return;
        for (IObserver obs : list) {
            Future<?> f = executor.submit(() -> {
                List<IObserver> current = subscribers.get(stock);
                if (current == null || !current.contains(obs)) return;
                try {
                    obs.update(stock, price);
                    notifyCount.merge(obs, 1, Integer::sum);
                } catch (Exception ignored) {}
            });
            pending.add(f);
        }
    }

    public void printReport() {
        waitForAllNotifications();
        System.out.println("=== Отчет по подписчикам ===");
        subscribers.forEach((s, list) -> {
            System.out.println("Акция " + s + ":");
            list.forEach(o -> System.out.println(" - " + o + " (" + notifyCount.getOrDefault(o, 0) + " уведомлений)"));
        });
    }

    public void waitForAllNotifications() {
        while (!pending.isEmpty()) {
            Future<?> f = pending.poll();
            if (f == null) continue;
            try { f.get(5, TimeUnit.SECONDS); } catch (Exception ignored) {}
        }
    }

    public void shutdown() {
        waitForAllNotifications();
        executor.shutdown();
    }
}