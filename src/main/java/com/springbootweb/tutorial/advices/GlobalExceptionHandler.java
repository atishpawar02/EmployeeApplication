package com.springbootweb.tutorial.advices;

import com.springbootweb.tutorial.exception.ResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {
        //Here we can write methods to handle exceptions globally across the application
        //For example, we can handle a specific exception like ResourceNotFoundException
        //or we can handle all exceptions in a generic way.
    @ExceptionHandler(ResourceNotFoundException.class)//All the ResourceNotFoundExceptions will in this application will be handled by this method
    public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException resourceNotFoundException){
        return ResponseEntity.status(404).body(resourceNotFoundException.getMessage());
    }

}
