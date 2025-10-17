package Prac_06.observer;

public interface ISubject {
    void register(String stock, IObserver observer);
    void unregister(String stock, IObserver observer);
    void publishPrice(String stock, double price);
    void printReport();
}