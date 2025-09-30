public class LuxuryRide extends Ride {
    
    public LuxuryRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }
    
    @Override
    public double calculateFare() {
        return getDistance() * 50.0;
    }
    
    public String getRideType() {
        return "LUXURY";
    }
}