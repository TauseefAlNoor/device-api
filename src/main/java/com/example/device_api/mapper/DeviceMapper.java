package com.example.device_api.mapper;

import com.example.device_api.dto.DeviceDto;
import com.example.device_api.dto.DeviceRequestDto;
import com.example.device_api.model.Device;
import org.springframework.stereotype.Component;

@Component
public class DeviceMapper {

    // Entity -> DTO
    public DeviceDto toDto(Device device) {
        if (device == null) return null;
        return DeviceDto.builder()
                .id(device.getId())
                .name(device.getName())
                .brand(device.getBrand())
                .state(device.getState())
                .creationTime(device.getCreationTime())
                .build();
    }

    // DTO -> Entity
    public Device toEntity(DeviceDto dto) {
        if (dto == null) return null;
        return Device.builder()
                .id(dto.getId())
                .name(dto.getName())
                .brand(dto.getBrand())
                .state(dto.getState())
                .creationTime(dto.getCreationTime())
                .build();
    }

    // Request DTO -> Entity (for create/update)
    public Device toEntity(DeviceRequestDto requestDto) {
        if (requestDto == null) return null;
        return Device.builder()
                .name(requestDto.getName())
                .brand(requestDto.getBrand())
                .state(requestDto.getState())
                .build();
    }
}
