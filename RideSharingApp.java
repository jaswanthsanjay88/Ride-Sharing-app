import java.util.Scanner;

public class RideSharingApp {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            long startTime = System.currentTimeMillis();
            
            System.out.print("Ride type: ");
            String rideType = scanner.nextLine().trim().toLowerCase();
            
            System.out.print("City: ");
            String city = scanner.nextLine().trim();
            
            System.out.print("Distance (km): ");
            double distance = scanner.nextDouble();
            
            long inputTime = System.currentTimeMillis() - startTime;
            
            if (distance <= 0) {
                System.out.println("Error: Invalid distance");
                return;
            }
            
            System.out.println("Processing your ride request...");
            
            RideManager.RideInfo rideInfo = RideManager.processRide(rideType, city, distance, inputTime);
            
            System.out.println("\n--- RIDE SUMMARY ---");
            System.out.println("City: " + city.toUpperCase());
            System.out.println("Ride Type: " + rideInfo.getRideType().toUpperCase());
            System.out.println("Driver: " + rideInfo.getDriverName());
            System.out.println("Vehicle: " + rideInfo.getVehicleNumber());
            System.out.println("Distance: " + distance + " km");
            System.out.println("Fare: Rs." + (int)rideInfo.getFinalFare());
            
            if (!rideType.equals(rideInfo.getRideType())) {
                System.out.println("\nNote: Switched to " + rideInfo.getRideType().toUpperCase() + " due to weather conditions");
            }
            
        } catch (Exception e) {
            System.out.println("Error: Invalid input");
        } finally {
            scanner.close();
        }
    }
}