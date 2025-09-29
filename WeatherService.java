public class WeatherService {
    
    public static String getWeatherCondition(String city) {
        return getConditionForCity(city);
    }
    
    public static double getWeatherMultiplier(String condition) {
        switch (condition.toLowerCase()) {
            case "rain": 
            case "heavy_rain": return 1.5;
            case "thunderstorm": return 2.0;
            case "snow": 
            case "blizzard": return 1.8;
            case "fog": return 1.3;
            case "cloudy": return 1.1;
            case "clear": return 1.0;
            default: return 1.0;
        }
    }
    
    public static String getDetailedWeather(String city) {
        String condition = getWeatherCondition(city);
        String description = getWeatherDescription(condition);
        int baseTemp = getCityBaseTemp(city);
        int temp = baseTemp + getConditionTempModifier(condition);
        return temp + "°C, " + description;
    }
    
    public static String getRecommendedRideType(String condition) {
        switch (condition.toLowerCase()) {
            case "rain":
            case "heavy_rain":
            case "thunderstorm":
                return "car";
            case "snow":
            case "blizzard":
                return "car";
            case "fog":
                return "car";
            case "clear":
            case "cloudy":
                return "bike";
            default:
                return "bike";
        }
    }
    
    public static String getWeatherWarning(String condition) {
        switch (condition.toLowerCase()) {
            case "rain":
                return "Light rain detected - Car recommended for comfort";
            case "heavy_rain":
                return "Heavy rain - Car strongly recommended";
            case "thunderstorm":
                return "Thunderstorm warning - Only enclosed vehicles recommended";
            case "snow":
                return "Snow conditions - Car recommended for safety";
            case "blizzard":
                return "Blizzard warning - Travel with extreme caution";
            case "fog":
                return "Foggy conditions - Car recommended for visibility";
            default:
                return "Good weather for any ride type";
        }
    }
    
    public static boolean isBadWeather(String condition) {
        return condition.toLowerCase().matches("rain|heavy_rain|thunderstorm|snow|blizzard|fog");
    }
    
    private static int getCityBaseTemp(String city) {
        String cityLower = city.toLowerCase();
        if (cityLower.contains("mumbai")) return 28;
        if (cityLower.contains("chennai")) return 29;
        if (cityLower.contains("delhi")) return 25;
        if (cityLower.contains("bangalore")) return 22;
        if (cityLower.contains("london")) return 15;
        if (cityLower.contains("new york")) return 18;
        if (cityLower.contains("tokyo")) return 20;
        return 22;
    }
    
    private static int getConditionTempModifier(String condition) {
        switch (condition) {
            case "rain": 
            case "heavy_rain": return -3;
            case "thunderstorm": return -5;
            case "snow": 
            case "blizzard": return -8;
            case "fog": return -2;
            case "cloudy": return -1;
            case "clear": return 3;
            default: return 0;
        }
    }
    
    private static String getWeatherDescription(String condition) {
        switch (condition) {
            case "rain": return "Light rain";
            case "heavy_rain": return "Heavy rain";
            case "thunderstorm": return "Thunderstorm";
            case "snow": return "Light snow";
            case "blizzard": return "Heavy snow";
            case "fog": return "Foggy";
            case "cloudy": return "Partly cloudy";
            case "clear": return "Clear sky";
            default: return "Partly cloudy";
        }
    }
    
    private static String getConditionForCity(String city) {
        String cityLower = city.toLowerCase();
        
        // Mumbai - monsoon city, often rainy
        if (cityLower.contains("mumbai")) {
            int rand = Math.abs(city.hashCode()) % 10;
            if (rand < 4) return "rain";
            if (rand < 6) return "heavy_rain";
            if (rand < 7) return "cloudy";
            return "clear";
        }
        
        // Delhi - varied weather
        if (cityLower.contains("delhi")) {
            int rand = Math.abs(city.hashCode()) % 10;
            if (rand < 2) return "fog";
            if (rand < 3) return "rain";
            if (rand < 5) return "cloudy";
            return "clear";
        }
        
        // London - often cloudy/rainy
        if (cityLower.contains("london")) {
            int rand = Math.abs(city.hashCode()) % 10;
            if (rand < 3) return "rain";
            if (rand < 6) return "cloudy";
            if (rand < 7) return "fog";
            return "clear";
        }
        
        // New York - varied weather
        if (cityLower.contains("new york")) {
            int rand = Math.abs(city.hashCode()) % 10;
            if (rand < 2) return "snow";
            if (rand < 4) return "rain";
            if (rand < 6) return "cloudy";
            return "clear";
        }
        
        // Default pattern for other cities
        int hash = Math.abs(city.hashCode());
        String[] conditions = {"clear", "rain", "cloudy", "fog", "heavy_rain", "thunderstorm"};
        return conditions[hash % conditions.length];
    }
}
