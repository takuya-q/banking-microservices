package service.exceptions;

public class SelfActionException extends RuntimeException {
    public SelfActionException(String message) {
        super(message);
    }
}
