package com.Xylem.Beelog.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidationException(MethodArgumentNotValidException exception){
        Map<String,String> errors = new HashMap<>();
//        A Simpler version of the below loop
//        List<ObjectError> ferror =  exception.getBindingResult().getAllErrors();
//        for(int i=0;i<ferror.size();i++){
//            String field = ((FieldError) ferror.get(i)).getField();
//            String msg = ((FieldError) ferror.get(i)).getDefaultMessage();
//            errors.put(field,msg);
//        }
        exception.getBindingResult().getAllErrors().forEach((error) -> {
            FieldError holder = (FieldError) error;
            errors.put(holder.getField(),holder.getDefaultMessage());
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,String>> resourceNotFoundException(Exception exception){
        Map<String,String> error = new HashMap<>();
        error.put("error",exception.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
