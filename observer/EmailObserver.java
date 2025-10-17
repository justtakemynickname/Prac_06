package Prac_06.observer;

public class EmailObserver implements IObserver {
    private final String email;
    public EmailObserver(String email) { this.email = email; }
    public void update(String stock, double price) {
        System.out.println("Email уведомление -> " + email + ": " + stock + " изменился до " + price);
    }
    public String toString() { return "Email(" + email + ")"; }
}