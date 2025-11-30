package com.example.device_api.service;

import com.example.device_api.dto.DeviceDto;
import com.example.device_api.dto.DevicePatchDto;
import com.example.device_api.dto.DeviceRequestDto;
import com.example.device_api.model.Device;


import java.util.List;
import java.util.Map;

public interface DeviceService {
    DeviceDto createDevice (DeviceRequestDto deviceDto);
    DeviceDto getSingleDevice(Long id);
    List<DeviceDto> getAllDevices();
    List<DeviceDto> getDevicesByBrand(String brand);
    List<DeviceDto> getDevicesByState(Device.State state);
    void deleteDevice(Long id);
    DeviceDto patchDevice(Long id, DevicePatchDto patchDto);
}
