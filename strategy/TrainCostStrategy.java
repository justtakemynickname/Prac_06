package Prac_06.strategy;

public class TrainCostStrategy implements ICostCalculationStrategy {
    public double calculateCost(TravelRequest r) {
        double base = r.distanceKm * 0.2;
        if (r.serviceClass == ServiceClass.BUSINESS) base *= 1.5;
        base += r.baggagePieces * 5;
        if (r.extraInsurance) base += 20;
        if (r.passengers >= 4) base *= 0.9;
        base *= r.passengers;
        switch (r.discountType) {
            case CHILD -> base *= 0.7;
            case SENIOR -> base *= 0.85;
            case STUDENT -> base *= 0.9;
        }
        return base;
    }
}