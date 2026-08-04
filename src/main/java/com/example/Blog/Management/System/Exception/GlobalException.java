package com.example.Blog.Management.System.Exception;

import com.example.Blog.Management.System.DTO.ExceptionRespDto;
import com.example.Blog.Management.System.DTO.ValidationExceptionRespDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationExceptionRespDto> handleMethodArgumentNotValidException(MethodArgumentNotValidException e,HttpServletRequest request) {

        Map<String,String> fieldErrors = new HashMap<>();
        e.getBindingResult().getAllErrors()
                .forEach(error ->
                        fieldErrors.put(error.getCode(), error.getDefaultMessage()));

        ValidationExceptionRespDto validationExceptionRespDto= new ValidationExceptionRespDto(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                e.getMessage(),
                request.getRequestURI(),
                fieldErrors
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(validationExceptionRespDto);
    }


    @ExceptionHandler(DuplicateResourceFoundException.class)
    public ResponseEntity<ExceptionRespDto> handleDuplicateResourceFoundException(DuplicateResourceFoundException e, HttpServletRequest request) {

        ExceptionRespDto exceptionRespDto = new ExceptionRespDto(
                LocalDate.now(),
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                e.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exceptionRespDto);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionRespDto> handleResourceNotFoundException(ResourceNotFoundException e,HttpServletRequest request) {
        ExceptionRespDto exceptionRespDto = new ExceptionRespDto(
                LocalDate.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                e.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exceptionRespDto);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionRespDto> handleException(RuntimeException e, HttpServletRequest request) {

        ExceptionRespDto exceptionRespDto = new ExceptionRespDto(
                LocalDate.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                e.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(exceptionRespDto);
    }

}
