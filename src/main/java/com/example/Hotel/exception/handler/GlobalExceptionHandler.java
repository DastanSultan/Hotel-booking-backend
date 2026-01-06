package com.example.Hotel.exception.handler;

import com.example.Hotel.exception.custom.BadRequestException;
import com.example.Hotel.exception.custom.ResourseNotFoundException;
import com.example.Hotel.exception.dto.ErrorResponse;
import com.example.Hotel.exception.dto.FieldErrorDto;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler{

    // Not found
    @ExceptionHandler(ResourseNotFoundException.class)
    public ResponseEntity<ErrorResponse> notFoundException(
            ResourseNotFoundException e,
            HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new com.example.Hotel.exception.dto.ErrorResponse(
                        HttpStatus.NO_CONTENT.value(),
                        HttpStatus.NOT_FOUND.name(),
                        e.getMessage(),
                        request.getRequestURI()
                )
        );
    }

    // Bad request
    @ExceptionHandler( BadRequestException.class)
    public ResponseEntity<ErrorResponse> badRequestException(
            BadRequestException e,
            HttpServletRequest request){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                new ErrorResponse(
                        HttpStatus.BAD_REQUEST.value(),
                        HttpStatus.BAD_REQUEST.name(),
                        e.getMessage(),
                        request.getRequestURI()
                )
        );
    }

    @ExceptionHandler( MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationException> exceptionHandler(MethodArgumentNotValidException ex){
        List<FieldErrorDto> errorDtos = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(e -> new FieldErrorDto(
                        e.getField(),
                        e.getDefaultMessage()
                )).toList();
        return ResponseEntity.badRequest().body(new ValidationException());
    }

}
