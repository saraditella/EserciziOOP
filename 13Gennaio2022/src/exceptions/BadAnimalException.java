package exceptions;

public class BadAnimalException extends RuntimeException {
    public BadAnimalException(String message) {
        super(message);
    }
}
