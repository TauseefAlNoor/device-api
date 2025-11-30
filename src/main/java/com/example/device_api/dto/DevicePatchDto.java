package com.example.device_api.dto;

import com.example.device_api.model.Device;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DevicePatchDto {
    private String name;
    private String brand;

    @Schema(description = "Device state", allowableValues = {"AVAILABLE", "IN_USE", "INACTIVE"})
    private Device.State state;
}

