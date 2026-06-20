package com.example.demo.util;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseStructure<T> {

    private int statusCode;
    private String message;
    private T data;
    
    public static <T> ResponseEntity<ResponseStructure<T>> build(HttpStatus status, String message, T data) {
        ResponseStructure<T> rs = new ResponseStructure<>();
        rs.setStatusCode(status.value());
        rs.setMessage(message);
        rs.setData(data);
        return new ResponseEntity<>(rs, status);
    }
}
