/**
 * CarRide class that extends Ride
 * Represents a car ride in the ride-sharing system
 * Fare calculation: distance × 20
 */
public class CarRide extends Ride {
    
    /**
     * Constructor for CarRide
     * @param driverName Name of the car driver
     * @param vehicleNumber Registration number of the car
     * @param distance Distance to be traveled in kilometers
     */
    public CarRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }
    

    
    /**
     * Implementation of calculateFare for car rides
     * Fare = distance × 20
     * @return Calculated fare for the car ride
     */
    @Override
    public double calculateFare() {
        return getDistance() * 20;
    }
}