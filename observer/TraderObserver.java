package Prac_06.observer;

public class TraderObserver implements IObserver {
    private final String name;
    public TraderObserver(String name) { this.name = name; }
    public void update(String stock, double price) {
        System.out.println("Трейдер " + name + ": " + stock + " теперь стоит " + price);
    }
    public String toString() { return "Трейдер " + name; }
}