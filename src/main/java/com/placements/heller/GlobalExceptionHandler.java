package com.placements.heller;

import java.util.HashMap;
import java.util.Map;
//import org.springframework.validation.FieldError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler 
{
    @ExceptionHandler(TaskNotFoundException.class)
    //@ResponseStatus(value=HttpStatus.NOT_FOUND,reason = "Task not found")
    public ResponseEntity<ResponseAPI<?>> handleTaskNotFound(TaskNotFoundException ex)
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ResponseAPI<>(false, ex.getMessage(), null));
    }
    //copied and I have no clue how this code works 
    @ExceptionHandler(MethodArgumentNotValidException.class)
     public ResponseEntity<ResponseAPI<Map<String,String>>> handleValidationExceptions(MethodArgumentNotValidException ex) 
     {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseAPI<>(false,"Validation failed",errors));
        /*
            List<FieldError> fieldErrors = ex.getBindingResult().getFieldErrors();
            for(FieldError error:fieldErrors)
            {
                String ef=error.getField();
                String message=error.getDefaultMessage();
                errors.put(ef,message);
            }
         */
    }
}
