package Prac_06;
import Prac_06.strategy.*;
import Prac_06.observer.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        runTravelDemo();
        System.out.println("\n---------------------------\n");
        runStockDemo();
    }

    static void runTravelDemo() {
        Scanner sc = new Scanner(System.in);
        TravelBookingContext ctx = new TravelBookingContext();
        System.out.println("Выберите транспорт: 1-Самолет, 2-Поезд, 3-Автобус");
        String choice = sc.nextLine();
        switch (choice) {
            case "1" -> ctx.setStrategy(new AirCostStrategy());
            case "2" -> ctx.setStrategy(new TrainCostStrategy());
            case "3" -> ctx.setStrategy(new BusCostStrategy());
            default -> { System.out.println("Неверный выбор"); return; }
        }
        System.out.print("Введите расстояние (км): ");
        double dist = parseDouble(sc.nextLine());
        System.out.print("Введите число пассажиров: ");
        int p = parseInt(sc.nextLine());
        System.out.print("Класс (1-Эконом, 2-Бизнес): ");
        ServiceClass cls = sc.nextLine().equals("2") ? ServiceClass.BUSINESS : ServiceClass.ECONOMY;
        System.out.print("Скидка (0-Нет, 1-Дети, 2-Пенсионеры, 3-Студенты): ");
        DiscountType d = switch (sc.nextLine()) {
            case "1" -> DiscountType.CHILD;
            case "2" -> DiscountType.SENIOR;
            case "3" -> DiscountType.STUDENT;
            default -> DiscountType.NONE;
        };
        System.out.print("Кол-во багажа: ");
        int b = parseInt(sc.nextLine());
        System.out.print("Страховка (y/n): ");
        boolean ins = sc.nextLine().equalsIgnoreCase("y");
        System.out.print("Пересадки: ");
        int t = parseInt(sc.nextLine());
        try {
            TravelRequest req = new TravelRequest(dist, p, cls, d, b, ins, t);
            double cost = ctx.calculateCost(req);
            System.out.printf("Стоимость поездки: %.2f\n", cost);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void runStockDemo() {
        StockExchange exchange = new StockExchange();
        TraderObserver trader = new TraderObserver("TraderAlice");
        AlgoTraderObserver algo = new AlgoTraderObserver("AlgoBot", 90.0, 150.0);
        EmailObserver email = new EmailObserver("investor@example.com");
        exchange.register("ACME", trader);
        exchange.register("ACME", algo);
        exchange.register("ACME", email);
        exchange.register("FOO", trader);
        exchange.register("FOO", algo);

        exchange.publishPrice("ACME", 100.0);
        exchange.publishPrice("ACME", 85.0);
        exchange.publishPrice("ACME", 160.0);
        exchange.publishPrice("FOO", 45.0);

        exchange.unregister("ACME", email);

        exchange.publishPrice("ACME", 120.0);
        exchange.waitForAllNotifications();
        exchange.printReport();
        exchange.shutdown();
    }

    static double parseDouble(String s) {
        try { return Double.parseDouble(s); } catch (Exception e) { return 0; }
    }
    static int parseInt(String s) {
        try { return Integer.parseInt(s); } catch (Exception e) { return 0; }
    }
}

