/**
 * Luxury car ride class extending the abstract Ride class
 * Implements fare calculation specific to luxury vehicles
 */
public class LuxuryRide extends Ride {
    
    /**
     * Constructor for LuxuryRide
     * @param driverName Name of the luxury car driver
     * @param vehicleNumber Luxury car registration number
     * @param distance Distance to be traveled in kilometers
     */
    public LuxuryRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }
    
    /**
     * Calculate fare for luxury car ride
     * Luxury fare: distance × 50 (premium option with high-end vehicles)
     * @return Calculated fare amount
     */
    @Override
    public double calculateFare() {
        return getDistance() * 50.0;
    }
    
    /**
     * Get ride type
     * @return String representation of ride type
     */
    public String getRideType() {
        return "LUXURY";
    }
}