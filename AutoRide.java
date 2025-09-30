public class AutoRide extends Ride {
    
    public AutoRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }
    
    @Override
    public double calculateFare() {
        return getDistance() * 12.0;
    }
    
    public String getRideType() {
        return "AUTO";
    }
}