package com.example.device_api.controller;

import com.example.device_api.dto.DeviceDto;
import com.example.device_api.dto.DevicePatchDto;
import com.example.device_api.dto.DeviceRequestDto;
import com.example.device_api.model.Device;
import com.example.device_api.service.DeviceService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/devices")
@RequiredArgsConstructor
public class DeviceController {

    private final DeviceService service;

    @Operation(summary = "Create new Device")
    @PostMapping
    public ResponseEntity<DeviceDto> createDevice(@RequestBody DeviceRequestDto deviceDto){
        DeviceDto device = service.createDevice(deviceDto);
        return ResponseEntity.status(201).body(device);
    }

    @Operation(summary = "Fully and/or partially update an existing device.")
    @PatchMapping(value = "/{id}", consumes = "application/merge-patch+json")
    public ResponseEntity<DeviceDto> updateDevice(@PathVariable Long id, @RequestBody DevicePatchDto mergePatchDocument){
        DeviceDto patched = service.patchDevice(id, mergePatchDocument);
        return ResponseEntity.ok(patched);
    }

    @Operation(summary = "Get a device based on ID")
    @GetMapping("/{id}")
    public ResponseEntity<DeviceDto> getDevice(@PathVariable Long id){
        return ResponseEntity.ok(service.getSingleDevice(id));
    }

    @Operation(summary = "Get all the devices")
    @GetMapping
    public ResponseEntity<List<DeviceDto>> getAllDevices(){
        return ResponseEntity.ok(service.getAllDevices());
    }

    @Operation(summary = "Get all the devices based on brand name")
    @GetMapping("/brand/{brand}")
    public ResponseEntity<List<DeviceDto>> getAllDevicesByBrand(@PathVariable String brand){
        return ResponseEntity.ok(service.getDevicesByBrand(brand));
    }

    @Operation(summary = "Get all the devices based on device state")
    @GetMapping("/state/{state}")
    public ResponseEntity<List<DeviceDto>> getAllDevicesByState(@PathVariable Device.State state){
        return ResponseEntity.ok(service.getDevicesByState(state));
    }

    @Operation(summary = "Delete a device based on id")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteDevice(@PathVariable Long id){
        service.deleteDevice(id);
        return ResponseEntity.noContent().build();
    }

}
