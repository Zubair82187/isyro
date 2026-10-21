package isyro_backend.exceptions;

public class TooManyImagesException extends RuntimeException{
    public TooManyImagesException(String message) {
        super(message);
    }
}
