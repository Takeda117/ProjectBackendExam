package it.project.progettobackend.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.util.HashMap;
import java.util.Map;

/**
 * Global exception handler for the application.
 * <p>
 * This class provides centralized exception handling across all controllers using
 * Spring's {@code @RestControllerAdvice}. It catches various types of exceptions
 * and converts them into appropriate HTTP responses with error messages.
 * </p>
 * <p>
 * Handled exception types include:
 * <ul>
 *   <li>Bean validation errors (MethodArgumentNotValidException)</li>
 *   <li>JSON parsing errors (HttpMessageNotReadableException)</li>
 *   <li>Business logic errors (RuntimeException)</li>
 *   <li>Unexpected errors (Exception)</li>
 * </ul>
 * </p>
 */
@RestControllerAdvice
public class GlobalExceptionHandler {


    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);


    /**
     * Handles bean validation errors.
     * <p>
     * This method is invoked when request DTO validation fails due to constraint
     * violations. It extracts all field errors and returns them as a map.
     * </p>
     *
     * @param ex the validation exception containing field errors
     * @return a ResponseEntity with HTTP 400 and a map of field names to error messages
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }


    /**
     * Handles JSON parsing and formatting errors.
     * <p>
     * This method is invoked when the request body contains malformed JSON or
     * when data types don't match the expected format.
     * </p>
     *
     * @param ex the exception indicating JSON parsing failure
     * @return a ResponseEntity with HTTP 400 and a user-friendly error message
     */
    @ExceptionHandler(org.springframework.http.converter.HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleJsonErrors(org.springframework.http.converter.HttpMessageNotReadableException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", "Il formato del JSON inviato non è valido. Controlla tipi di dati e sintassi.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }


    /**
     * Handles business logic errors.
     * <p>
     * This method catches RuntimeExceptions thrown by service layer methods when
     * business rules are violated or expected resources are not found.
     * </p>
     *
     * @param ex the runtime exception with the business error message
     * @return a ResponseEntity with HTTP 400 and the exception message
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handleBusinessErrors(RuntimeException ex) {

        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }


    /**
     * Handles all unexpected exceptions.
     * <p>
     * This is a catch-all handler for any exceptions not specifically handled by other
     * methods. It logs the full stack trace for debugging and returns a generic error
     * message to avoid exposing sensitive system information.
     * </p>
     *
     * @param ex the unexpected exception
     * @return a ResponseEntity with HTTP 500 and a generic error message
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleGenericException(Exception ex) {

        logger.error("ERRORE IMPREVISTO: ", ex);


        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("error", "Si è verificato un errore interno al server. Riprova più tardi.");

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}
