package isyro_backend.exceptions;

public class ProductCategoryAlreadyExistsException extends RuntimeException {
    public ProductCategoryAlreadyExistsException(String message) {
        super(message);
    }
}
