package com.example.demo.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHaldler {

    @ExceptionHandler(RuntimeException.class)
    public Map<String,String> handleException(RuntimeException ex){

        Map<String,String> error = new HashMap<>();
        error.put("error", ex.getMessage());

        return error;
    }
}
