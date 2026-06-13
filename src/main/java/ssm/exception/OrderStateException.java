package ssm.exception;

/**
 * Thrown when an order state transition is invalid or fails.
 */
public class OrderStateException extends RuntimeException {

    private final int currentStatusCode;
    private final int targetStatusCode;

    public OrderStateException(String message) {
        super(message);
        this.currentStatusCode = -1;
        this.targetStatusCode = -1;
    }

    public OrderStateException(String message, int currentStatusCode, int targetStatusCode) {
        super(message);
        this.currentStatusCode = currentStatusCode;
        this.targetStatusCode = targetStatusCode;
    }

    public int getCurrentStatusCode() {
        return currentStatusCode;
    }

    public int getTargetStatusCode() {
        return targetStatusCode;
    }
}
