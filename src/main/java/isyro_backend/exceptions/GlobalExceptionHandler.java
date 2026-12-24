package isyro_backend.exceptions;


import isyro_backend.entity.ResponseError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.dao.DataAccessException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.support.MissingServletRequestPartException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {


    @ExceptionHandler(BusinessAlreadyExistsException.class)
    public ResponseEntity<Object> businessAlreadyExistsException(
            BusinessAlreadyExistsException e) {

        return responseEntity(HttpStatus.BAD_REQUEST, e);
    }


    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<Object> invalidCredentialsException(
            InvalidCredentialsException e) {

        return responseEntity(HttpStatus.UNAUTHORIZED, e);
    }

    @ExceptionHandler(BusinessNotFoundException.class)
    public ResponseEntity<Object> businessNotFoundException(BusinessNotFoundException e) {
        return responseEntity(HttpStatus.NOT_FOUND, e);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Object> productNotFoundException(ProductNotFoundException e) {
        return responseEntity(HttpStatus.NOT_FOUND, e);
    }

    @ExceptionHandler(ProductCategoryNotFoundException.class)
    public ResponseEntity<Object> productCategoryNotFoundException(ProductCategoryNotFoundException e) {
        return responseEntity(HttpStatus.NOT_FOUND, e);
    }

    @ExceptionHandler(ProductCategoryAlreadyExistsException.class)
    public ResponseEntity<Object> productCategoryConflict(ProductCategoryAlreadyExistsException e) {
        return responseEntity(HttpStatus.CONFLICT, e);
    }

    @ExceptionHandler(ProductCategoryInUseException.class)
    public ResponseEntity<Object> productCategoryInUse(ProductCategoryInUseException e) {
        return responseEntity(HttpStatus.CONFLICT, e);
    }

    @ExceptionHandler({MethodArgumentNotValidException.class, HttpMessageNotReadableException.class})
    public ResponseEntity<Object> invalidRequest(Exception e) {
        return responseEntity(HttpStatus.BAD_REQUEST, "Invalid request", Map.of());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> invalidArgument(IllegalArgumentException e) {
        return responseEntity(HttpStatus.BAD_REQUEST, e);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Object> unavailableAuthProvider(IllegalStateException e) {
        log.error("Authentication provider is unavailable", e);
        return responseEntity(HttpStatus.SERVICE_UNAVAILABLE, "Email verification is not configured", Map.of());
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Object> databaseError(DataAccessException e) {
        log.error("Database operation failed", e);
        return responseEntity(HttpStatus.INTERNAL_SERVER_ERROR, "A database error occurred", Map.of());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> unexpectedError(Exception e) {
        log.error("Unexpected server error", e);
        return responseEntity(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred", Map.of());
    }


    @ExceptionHandler(ImageNotFoundException.class)
    public ResponseEntity<Object> imageNotFoundException(ImageNotFoundException e) {
        log.error("Image not found exception", e);
        return responseEntity(HttpStatus.NOT_FOUND, e);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Object> noResourceFound(NoResourceFoundException e){
        log.error("No resource found: {}", e.getResourcePath());

        ResponseError responseError = new ResponseError(LocalDateTime.now(),
                "API endpoint not found. Please check the request URL.",
                HttpStatus.NOT_FOUND.value());

        return responseEntity(HttpStatus.NOT_FOUND, e);
    }

    @ExceptionHandler(MissingServletRequestPartException.class)
    public ResponseEntity<Object> requestPartMissing(MissingServletRequestPartException exception){
        log.error("Missing request part exception", exception);
        String message = "Required part '" +
                exception.getRequestPartName() + "' is missing";

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "message", message,
                        "status", HttpStatus.BAD_REQUEST.value()
                ));
    }


    @ExceptionHandler(TooManyImagesException.class)
    public ResponseEntity<Object> tooManyImagesException(TooManyImagesException e) {
        log.error("Too many images exception", e);
        return responseEntity(HttpStatus.BAD_REQUEST, e);
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<Object> mediaTypeNotSupportedException(HttpMediaTypeNotSupportedException e) {
        log.error("Media type not supported", e);
        return responseEntity(HttpStatus.UNSUPPORTED_MEDIA_TYPE, e);
    }

    private ResponseEntity<Object> responseEntity(HttpStatus status, Exception exception){
        ResponseError responseError = new ResponseError(LocalDateTime.now(), exception.getMessage(), status.value());
        return new ResponseEntity<>(responseError, status);
    }

    private ResponseEntity<Object> responseEntity(HttpStatus status, String message, Map<String, String> errors){
        ResponseError responseError = new ResponseError(
                LocalDateTime.now(),
                message,
                status.value()
        );
        return new ResponseEntity<>(responseError, status);
    }


}
