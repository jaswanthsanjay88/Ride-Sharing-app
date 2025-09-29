/**
 * Custom exception class for handling invalid ride types
 * in the ride-sharing system.
 */
public class InvalidRideTypeException extends Exception {
    
    /**
     * Constructor for InvalidRideTypeException
     * @param message Error message describing the invalid ride type
     */
    public InvalidRideTypeException(String message) {
        super(message);
    }
}