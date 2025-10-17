package Prac_06.strategy;

public class BusCostStrategy implements ICostCalculationStrategy {
    public double calculateCost(TravelRequest r) {
        double base = r.distanceKm * 0.1;
        if (r.serviceClass == ServiceClass.BUSINESS) base *= 1.3;
        base += r.baggagePieces * 3;
        if (r.extraInsurance) base += 10;
        base *= r.passengers;
        switch (r.discountType) {
            case CHILD -> base *= 0.8;
            case SENIOR -> base *= 0.9;
            case STUDENT -> base *= 0.95;
        }
        return base;
    }
}