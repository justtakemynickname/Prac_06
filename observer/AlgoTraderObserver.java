package Prac_06.observer;

public class AlgoTraderObserver implements IObserver {
    private final String name;
    private final double buyThreshold;
    private final double sellThreshold;
    public AlgoTraderObserver(String name, double buyThreshold, double sellThreshold) {
        this.name = name;
        this.buyThreshold = buyThreshold;
        this.sellThreshold = sellThreshold;
    }
    public void update(String stock, double price) {
        if (price < buyThreshold)
            System.out.println("Алго-бот " + name + " покупает " + stock + " по " + price);
        else if (price > sellThreshold)
            System.out.println("Алго-бот " + name + " продает " + stock + " по " + price);
        else
            System.out.println("Алго-бот " + name + " удерживает " + stock + " при " + price);
    }
    public String toString() { return "Алго-бот " + name; }
}