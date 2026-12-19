package xyz.fabcode.whatsinmyfridge.services.vision;

public class NoValidParserException extends RuntimeException {
    public NoValidParserException() {
        super("No parser found for this type of receipt");
    }
}
