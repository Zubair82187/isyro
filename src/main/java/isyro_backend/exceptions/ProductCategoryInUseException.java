package isyro_backend.exceptions;

public class ProductCategoryInUseException extends RuntimeException {
    public ProductCategoryInUseException(String message) {
        super(message);
    }
}
