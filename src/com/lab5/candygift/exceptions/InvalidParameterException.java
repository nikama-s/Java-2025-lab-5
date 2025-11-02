package exceptions;

/**
 * Exception for invalid parameters (input data).
 * Used when passed parameters do not meet requirements.
 */
public class InvalidParameterException extends RuntimeException {
    /**
     * Exception constructor.
     *
     * @param message error description
     */
    public InvalidParameterException(String message) {
        super(message);
    }
}

