package Prac_06.strategy;

public class TravelRequest {
    public double distanceKm;
    public int passengers;
    public ServiceClass serviceClass;
    public DiscountType discountType;
    public int baggagePieces;
    public boolean extraInsurance;
    public int transfers;
    public TravelRequest(double distanceKm, int passengers, ServiceClass serviceClass,
                         DiscountType discountType, int baggagePieces,
                         boolean extraInsurance, int transfers) {
        this.distanceKm = distanceKm;
        this.passengers = passengers;
        this.serviceClass = serviceClass;
        this.discountType = discountType;
        this.baggagePieces = baggagePieces;
        this.extraInsurance = extraInsurance;
        this.transfers = transfers;
    }
}