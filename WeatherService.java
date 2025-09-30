public class WeatherService {
    
    public static String getWeatherCondition(String city) {
        String realTimeCondition = getRealTimeWeather(city);
        return realTimeCondition != null ? realTimeCondition : getConditionForCity(city);
    }
    
    private static String getRealTimeWeather(String city) {
        try {
            double[] coords = getCityCoordinates(city);
            if (coords == null) return null;
            
            String url = String.format(
                "https://api.open-meteo.com/v1/forecast?latitude=%.2f&longitude=%.2f&current=temperature_2m,wind_speed_10m,precipitation,weather_code",
                coords[0], coords[1]
            );
            
            String response = HttpClient.makeRequest(url);
            if (response != null) {
                return parseWeatherResponse(response);
            }
        } catch (Exception e) {
            System.err.println("Real-time weather failed, using fallback");
        }
        return null;
    }
    
    private static double[] getCityCoordinates(String city) {
        String cityLower = city.toLowerCase();
        if (cityLower.contains("mumbai")) return new double[]{19.0760, 72.8777};
        if (cityLower.contains("delhi")) return new double[]{28.7041, 77.1025};
        if (cityLower.contains("london")) return new double[]{51.5074, -0.1278};
        if (cityLower.contains("new york")) return new double[]{40.7128, -74.0060};
        if (cityLower.contains("chennai")) return new double[]{13.0827, 80.2707};
        if (cityLower.contains("bangalore")) return new double[]{12.9716, 77.5946};
        if (cityLower.contains("tokyo")) return new double[]{35.6762, 139.6503};
        if (cityLower.contains("paris")) return new double[]{48.8566, 2.3522};
        return null;
    }
    
    private static String parseWeatherResponse(String response) {
        try {
            if (response.contains("\"precipitation\":")) {
                String precipStr = response.substring(response.indexOf("\"precipitation\":") + 16);
                double precipitation = Double.parseDouble(precipStr.substring(0, precipStr.indexOf(",")));
                if (precipitation > 0.1) {
                    if (response.contains("\"temperature_2m\":")) {
                        String tempStr = response.substring(response.indexOf("\"temperature_2m\":") + 17);
                        double temp = Double.parseDouble(tempStr.substring(0, tempStr.indexOf(",")));
                        if (temp < 2) return "snow";
                        if (temp < 10) return "heavy_rain";
                    }
                    return "rain";
                }
            }
            
            if (response.contains("\"wind_speed_10m\":")) {
                String windStr = response.substring(response.indexOf("\"wind_speed_10m\":") + 17);
                double windSpeed = Double.parseDouble(windStr.substring(0, windStr.indexOf(",")));
                if (windSpeed > 25) return "thunderstorm";
                if (windSpeed > 15) return "fog";
            }
            
            if (response.contains("\"weather_code\":")) {
                String codeStr = response.substring(response.indexOf("\"weather_code\":") + 15);
                int code = Integer.parseInt(codeStr.substring(0, Math.min(2, codeStr.length())));
                
                if (code >= 61 && code <= 67) return "rain";
                if (code >= 71 && code <= 77) return "snow";
                if (code >= 95 && code <= 99) return "thunderstorm";
                if (code >= 45 && code <= 48) return "fog";
                if (code >= 1 && code <= 3) return "cloudy";
            }
            
            if (response.contains("\"temperature_2m\":")) {
                String tempStr = response.substring(response.indexOf("\"temperature_2m\":") + 17);
                double temp = Double.parseDouble(tempStr.substring(0, tempStr.indexOf(",")));
                if (temp < 0) return "snow";
                if (temp > 35) return "clear";
            }
            
            return "clear";
        } catch (Exception e) {
            return null;
        }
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
        String cityLower = city.toLowerCase().trim();
        
        if (cityLower.contains("mumbai") || cityLower.contains("bombay")) {
            int hour = (int) (System.currentTimeMillis() / 3600000) % 24;
            if (hour >= 14 && hour <= 18) return "heavy_rain";
            if (hour >= 6 && hour <= 10) return "rain";
            return Math.random() < 0.6 ? "rain" : "cloudy";
        }
        
        if (cityLower.contains("delhi")) {
            int month = java.time.LocalDate.now().getMonthValue();
            if (month >= 11 || month <= 2) return "fog";
            if (month >= 7 && month <= 9) return "rain";
            return Math.random() < 0.4 ? "cloudy" : "clear";
        }
        
        if (cityLower.contains("london")) {
            return Math.random() < 0.7 ? (Math.random() < 0.5 ? "rain" : "cloudy") : "clear";
        }
        
        if (cityLower.contains("new york")) {
            int month = java.time.LocalDate.now().getMonthValue();
            if (month >= 12 || month <= 3) return Math.random() < 0.4 ? "snow" : "clear";
            if (month >= 6 && month <= 8) return Math.random() < 0.3 ? "thunderstorm" : "clear";
            return Math.random() < 0.4 ? "rain" : "clear";
        }
        
        if (cityLower.contains("seattle")) return "rain";
        if (cityLower.contains("moscow")) return "snow";
        if (cityLower.contains("singapore")) return "thunderstorm";
        if (cityLower.contains("chennai")) return Math.random() < 0.5 ? "rain" : "clear";
        
        int hash = Math.abs(city.hashCode());
        String[] conditions = {"clear", "rain", "cloudy", "fog", "heavy_rain", "thunderstorm"};
        return conditions[hash % conditions.length];
    }
}
