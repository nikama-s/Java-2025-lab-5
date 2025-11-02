package exceptions;

/**
 * Exception thrown when an object is not found by search condition.
 * Used in search methods when result is not found.
 */
public class NotFoundException extends Exception {
    /**
     * Exception constructor.
     *
     * @param message error description
     */
    public NotFoundException(String message) {
        super(message);
    }
}

