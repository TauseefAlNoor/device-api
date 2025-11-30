package com.example.device_api.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException (String message){
        super("Resource not found");
    }
}
