package com.example.device_api.dto;

import com.example.device_api.model.Device;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceRequestDto {
    private String name;
    private String brand;
    @Schema(description = "Device state")
    @NotNull
    private Device.State state;
}
