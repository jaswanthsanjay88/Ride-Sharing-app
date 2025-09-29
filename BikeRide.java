/**
 * BikeRide class that extends Ride
 * Represents a bike ride in the ride-sharing system
 * Fare calculation: distance × 10
 */
public class BikeRide extends Ride {
    
    /**
     * Constructor for BikeRide
     * @param driverName Name of the bike rider/driver
     * @param vehicleNumber Registration number of the bike
     * @param distance Distance to be traveled in kilometers
     */
    public BikeRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }
    

    
    /**
     * Implementation of calculateFare for bike rides
     * Fare = distance × 10
     * @return Calculated fare for the bike ride
     */
    @Override
    public double calculateFare() {
        return getDistance() * 10;
    }
}