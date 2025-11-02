package exceptions;

/**
 * Exception thrown when the gift is full (array is full).
 * Used when trying to add a candy to a full gift.
 */
public class GiftOverflowException extends RuntimeException {
    /**
     * Exception constructor.
     *
     * @param message error description
     */
    public GiftOverflowException(String message) {
        super(message);
    }
}

