package com.example.device_api.controller;

import com.example.device_api.dto.DeviceDto;
import com.example.device_api.dto.DeviceRequestDto;
import com.example.device_api.model.Device;
import com.example.device_api.service.DeviceService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DeviceController.class)
class DeviceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DeviceService service;

    @Autowired
    private ObjectMapper mapper;

    private DeviceDto deviceDto;

    @BeforeEach
    void setup() {
        deviceDto = DeviceDto.builder()
                .id(1L)
                .name("Drill")
                .brand("Bosch")
                .state(Device.State.AVAILABLE)
                .creationTime(LocalDateTime.now())
                .build();
    }

    @Test
    void createDevice_shouldReturn201() throws Exception {
        when(service.createDevice(any(DeviceRequestDto.class))).thenReturn(deviceDto);

        mockMvc.perform(post("/api/devices")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(deviceDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Drill"))
                .andExpect(jsonPath("$.brand").value("Bosch"));
    }

    @Test
    void getDevice_shouldReturnDevice() throws Exception {
        when(service.getSingleDevice(1L)).thenReturn(deviceDto);

        mockMvc.perform(get("/api/devices/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Drill"))
                .andExpect(jsonPath("$.brand").value("Bosch"));
    }

    @Test
    void getAllDevices_shouldReturnList() throws Exception {
        when(service.getAllDevices()).thenReturn(Arrays.asList(deviceDto));

        mockMvc.perform(get("/api/devices"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Drill"));
    }

    // PATCH test (partial update)
    @Test
    void patchDevice_shouldReturnUpdatedDevice() throws Exception {
        DeviceDto updated = DeviceDto.builder()
                .id(1L)
                .name("Updated Drill")
                .brand("Bosch")
                .state(Device.State.AVAILABLE)
                .build();

        // Service mock
        when(service.patchDevice(any(Long.class), any())).thenReturn(updated);

        mockMvc.perform(patch("/api/devices/1")
                        .contentType("application/merge-patch+json")
                        .content("{\"name\":\"Updated Drill\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Drill"));
    }

    @Test
    void deleteDevice_shouldReturn204() throws Exception {
        mockMvc.perform(delete("/api/devices/delete/1"))
                .andExpect(status().isNoContent());
    }


    @Test
    void shouldReturnBadRequest_WhenInvalidStateProvided() throws Exception {
        // invalid request JSON
        String invalidJson = """
                {
                  "name": "Laptop X",
                  "brand": "Brand Y",
                  "state": "BROKEN"
                }
                """;

        mockMvc.perform(post("/api/devices")
                        .content(invalidJson)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Invalid value for state"));
    }
}