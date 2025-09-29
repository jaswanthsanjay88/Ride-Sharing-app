import java.util.Scanner;

/**
 * Professional ride-sharing application with automatic system detection
 */
public class RideSharingApp {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            // Capture start time for timing analysis
            long startTime = System.currentTimeMillis();
            
            // Get user inputs
            System.out.print("Ride type: ");
            String rideType = scanner.nextLine().trim().toLowerCase();
            
            System.out.print("City: ");
            String city = scanner.nextLine().trim();
            
            System.out.print("Distance (km): ");
            double distance = scanner.nextDouble();
            
            // Calculate input timing
            long inputTime = System.currentTimeMillis() - startTime;
            
            // Validate input
            if (distance <= 0) {
                System.out.println("Error: Invalid distance");
                return;
            }
            
            // Process ride with automatic detection
            RideManager.RideInfo rideInfo = RideManager.processRide(rideType, city, distance, inputTime);
            
            // Display results professionally
            System.out.println();
            System.out.println("Ride Type: " + rideInfo.getRideType().toUpperCase());
            System.out.println("Driver: " + rideInfo.getDriverName());
            System.out.println("Vehicle: " + rideInfo.getVehicleNumber());
            System.out.println("Distance: " + distance + " km");
            
            // Show fare
            System.out.println("Fare: ₹" + (int)rideInfo.getFinalFare());
            
            // Show system recommendations if ride type was changed
            if (!rideType.equals(rideInfo.getRideType())) {
                System.out.println("Note: Recommended " + rideInfo.getRideType() + " based on conditions");
            }
            
        } catch (Exception e) {
            System.out.println("Error: Invalid input");
        } finally {
            scanner.close();
        }
    }
}