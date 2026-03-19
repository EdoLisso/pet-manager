package com.petmanager.exception;

import com.petmanager.constants.PetConstants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PetNotFoundException.class)
    public ResponseEntity<ApiError> handlePetNotFound(PetNotFoundException exception) {
        var petNotFoundError = ApiError.of(
                HttpStatus.NOT_FOUND.value(),
                PetConstants.ErrorMessages.NOT_FOUND,
                exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(petNotFoundError);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException exception) {
        List<String> validationErrorMessages = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> "'%s': %s".formatted(fieldError.getField(), fieldError.getDefaultMessage()))
                .toList();

        var validationError = ApiError.of(
                HttpStatus.BAD_REQUEST.value(),
                PetConstants.ErrorMessages.VALIDATION_FAILED,
                validationErrorMessages
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(validationError);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleUnexpectedError(Exception exception) {
        var unexpectedError = ApiError.of(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                PetConstants.ErrorMessages.UNEXPECTED_ERROR,
                exception.getMessage()
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(unexpectedError);
    }
}