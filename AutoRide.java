/**
 * Auto rickshaw ride class extending the abstract Ride class
 * Implements fare calculation specific to auto rickshaws
 */
public class AutoRide extends Ride {
    
    /**
     * Constructor for AutoRide
     * @param driverName Name of the auto driver
     * @param vehicleNumber Auto rickshaw registration number
     * @param distance Distance to be traveled in kilometers
     */
    public AutoRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }
    
    /**
     * Calculate fare for auto rickshaw ride
     * Auto fare: distance × 12 (affordable option)
     * @return Calculated fare amount
     */
    @Override
    public double calculateFare() {
        return getDistance() * 12.0;
    }
    
    /**
     * Get ride type
     * @return String representation of ride type
     */
    public String getRideType() {
        return "AUTO";
    }
}