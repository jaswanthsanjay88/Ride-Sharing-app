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
        boolean isUrgent = inputTimeMs < 10000;
        
        String normalizedType = normalizeRideType(requestedType);
        
        String weatherCondition = WeatherService.getWeatherCondition(city);
        String recommendedType = WeatherService.getRecommendedRideType(weatherCondition);
        
        String finalType = normalizedType;
        if (WeatherService.isBadWeather(weatherCondition)) {
            finalType = recommendedType;
        }
        
        Ride ride = createRide(finalType, distance);
        double baseFare = ride.calculateFare();
        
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
    
    private static String normalizeRideType(String input) {
        String normalized = input.toLowerCase().trim();
        
        if (normalized.contains("bik") || normalized.equals("bike")) return "bike";
        if (normalized.contains("car") || normalized.contains("cab")) return "car";
        if (normalized.contains("auto") || normalized.contains("rick")) return "auto";
        if (normalized.contains("lux") || normalized.contains("premium")) return "luxury";
        
        return "bike";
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