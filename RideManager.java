/**
 * Professional ride management system with automatic detection
 */
public class RideManager {
    
    public static class RideInfo {
        private String rideType;
        private double baseFare;
        private double finalFare;
        private String driverName;
        private String vehicleNumber;
        private boolean isUrgent;
        private String weatherCondition;
        
        public RideInfo(String rideType, double baseFare, double finalFare, 
                       String driverName, String vehicleNumber, boolean isUrgent, String weather) {
            this.rideType = rideType;
            this.baseFare = baseFare;
            this.finalFare = finalFare;
            this.driverName = driverName;
            this.vehicleNumber = vehicleNumber;
            this.isUrgent = isUrgent;
            this.weatherCondition = weather;
        }
        
        public String getRideType() { return rideType; }
        public double getBaseFare() { return baseFare; }
        public double getFinalFare() { return finalFare; }
        public String getDriverName() { return driverName; }
        public String getVehicleNumber() { return vehicleNumber; }
        public boolean isUrgent() { return isUrgent; }
        public String getWeatherCondition() { return weatherCondition; }
    }
    
    public static RideInfo processRide(String requestedType, String city, double distance, long inputTimeMs) {
        // Detect urgency based on input timing (fast input = urgent)
        boolean isUrgent = inputTimeMs < 10000; // Less than 10 seconds = urgent
        
        // Get weather condition
        String weatherCondition = WeatherService.getWeatherCondition(city);
        String recommendedType = WeatherService.getRecommendedRideType(weatherCondition);
        
        // Determine final ride type (weather overrides user preference if bad weather)
        String finalType = requestedType;
        if (WeatherService.isBadWeather(weatherCondition)) {
            finalType = recommendedType;
        }
        
        // Create ride object and calculate fare
        Ride ride = createRide(finalType, distance);
        double baseFare = ride.calculateFare();
        
        // Apply multipliers
        double weatherMultiplier = WeatherService.getWeatherMultiplier(weatherCondition);
        double urgencyMultiplier = isUrgent ? 1.2 : 1.0;
        double finalFare = baseFare * weatherMultiplier * urgencyMultiplier;
        
        return new RideInfo(finalType, baseFare, finalFare, 
                           ride.getDriverName(), ride.getVehicleNumber(), 
                           isUrgent, weatherCondition);
    }
    
    private static Ride createRide(String rideType, double distance) {
        String driverName = getDriverName(rideType);
        String vehicleNumber = getVehicleNumber(rideType);
        
        try {
            switch (rideType.toLowerCase()) {
                case "bike":
                    return new BikeRide(driverName, vehicleNumber, distance);
                case "car":
                    return new CarRide(driverName, vehicleNumber, distance);
                case "auto":
                    return new AutoRide(driverName, vehicleNumber, distance);
                case "luxury":
                    return new LuxuryRide(driverName, vehicleNumber, distance);
                default:
                    return new CarRide(driverName, vehicleNumber, distance);
            }
        } catch (Exception e) {
            return new CarRide(driverName, vehicleNumber, distance);
        }
    }
    
    private static String getDriverName(String rideType) {
        switch (rideType.toLowerCase()) {
            case "bike": return "R. Kumar";
            case "car": return "S. Sharma";
            case "auto": return "M. Yadav";
            case "luxury": return "A. Singh";
            default: return "Driver";
        }
    }
    
    private static String getVehicleNumber(String rideType) {
        int num = 1000 + (int)(Math.random() * 9000);
        switch (rideType.toLowerCase()) {
            case "bike": return "MH12BK" + num;
            case "car": return "MH12CR" + num;
            case "auto": return "MH12AT" + num;
            case "luxury": return "MH12LX" + num;
            default: return "MH12XX" + num;
        }
    }
}