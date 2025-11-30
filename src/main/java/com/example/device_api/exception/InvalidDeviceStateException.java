package com.example.device_api.exception;

public class InvalidDeviceStateException extends RuntimeException{
    public InvalidDeviceStateException(String state){
        super("Invalid device state: " + state + ". Allowed values: AVAILABLE , IN_USE, INACTIVE");
    }
}
