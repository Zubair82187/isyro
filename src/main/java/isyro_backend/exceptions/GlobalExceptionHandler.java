package isyro_backend.exceptions;


import isyro_backend.entity.ResponseError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.dao.DataAccessException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import lombok.extern.slf4j.Slf4j;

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

    @ExceptionHandler({MethodArgumentNotValidException.class, HttpMessageNotReadableException.class})
    public ResponseEntity<Object> invalidRequest(Exception e) {
        return responseEntity(HttpStatus.BAD_REQUEST, "Invalid request", Map.of());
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
