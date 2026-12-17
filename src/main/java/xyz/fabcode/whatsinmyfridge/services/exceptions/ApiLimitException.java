package xyz.fabcode.whatsinmyfridge.services.exceptions;

public class ApiLimitException extends Exception {
    public ApiLimitException(String message) {
        super(message);
    }
}
