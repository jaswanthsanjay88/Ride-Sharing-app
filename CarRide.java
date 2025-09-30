public class CarRide extends Ride {
    
    public CarRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }
    
    @Override
    public double calculateFare() {
        return getDistance() * 20;
    }
}