package Prac_06.strategy;

public class AirCostStrategy implements ICostCalculationStrategy {
    public double calculateCost(TravelRequest r) {
        double base = r.distanceKm * 0.5;
        if (r.serviceClass == ServiceClass.BUSINESS) base *= 1.8;
        base += r.baggagePieces * 15;
        if (r.extraInsurance) base += 50;
        base += r.transfers * 30;
        base *= r.passengers;
        switch (r.discountType) {
            case CHILD -> base *= 0.6;
            case SENIOR -> base *= 0.8;
            case STUDENT -> base *= 0.9;
        }
        return base;
    }
}
