package com.example.device_api.exception;

public class DeviceNotFoundException extends RuntimeException {
    public DeviceNotFoundException(Long id) {
        super("Device not found with id: " + id);
    }

    public DeviceNotFoundException(String message) {
        super(message);
    }
}
