package isyro_backend.exceptions;

public class BusinessAlreadyExistsException extends RuntimeException {

    public BusinessAlreadyExistsException(String message) {
        super(message);
    }
}