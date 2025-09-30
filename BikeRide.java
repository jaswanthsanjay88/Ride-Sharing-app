public class BikeRide extends Ride {
    
    public BikeRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }
    
    @Override
    public double calculateFare() {
        return getDistance() * 10;
    }
}