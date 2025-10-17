package Prac_06.strategy;

public class TravelBookingContext {
    private ICostCalculationStrategy strategy;
    public void setStrategy(ICostCalculationStrategy strategy) {
        this.strategy = strategy;
    }
    public double calculateCost(TravelRequest request) {
        if (strategy == null || request == null || request.distanceKm <= 0 || request.passengers <= 0)
            throw new IllegalArgumentException("Некорректные входные данные или стратегия не установлена");
        return strategy.calculateCost(request);
    }
}