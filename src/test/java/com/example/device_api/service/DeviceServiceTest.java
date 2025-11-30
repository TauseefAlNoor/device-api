package com.example.device_api.service;

import com.example.device_api.dto.DeviceDto;
import com.example.device_api.dto.DevicePatchDto;
import com.example.device_api.dto.DeviceRequestDto;
import com.example.device_api.mapper.DeviceMapper;
import com.example.device_api.model.Device;
import com.example.device_api.repository.DeviceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class DeviceServiceTest {

    private DeviceRepository repo;
    private DeviceMapper mapper;
    private DeviceServiceImpl service;

    @BeforeEach
    void setUp() {
        repo = mock(DeviceRepository.class);
        mapper = new DeviceMapper(); // inject mapper
        service = new DeviceServiceImpl(repo, mapper);
    }

    @Test
    void createDevice_shouldReturnSavedDevice() {
        Device device = Device.builder()
                .id(1L)
                .name("Drill")
                .brand("Bosch")
                .state(Device.State.AVAILABLE)
                .creationTime(LocalDateTime.now())
                .build();

        when(repo.save(any(Device.class))).thenReturn(device);

        DeviceRequestDto dto = DeviceRequestDto.builder()
                .name("Drill")
                .brand("Bosch")
                .state(Device.State.AVAILABLE)
                .build();

        DeviceDto result = service.createDevice(dto);

        assertEquals("Drill", result.getName());
        assertEquals("Bosch", result.getBrand());
        assertEquals(Device.State.AVAILABLE, result.getState());
        verify(repo, times(1)).save(any(Device.class));
    }

    @Test
    void getAllDevices_shouldReturnList() {
        List<Device> devices = Arrays.asList(
                Device.builder().id(1L).name("A").brand("X").state(Device.State.AVAILABLE).build(),
                Device.builder().id(2L).name("B").brand("Y").state(Device.State.IN_USE).build()
        );
        when(repo.findAll()).thenReturn(devices);

        List<DeviceDto> result = service.getAllDevices();

        assertEquals(2, result.size());
        assertEquals("A", result.get(0).getName());
        verify(repo, times(1)).findAll();
    }

    @Test
    void getSingleDevice_shouldReturnDevice() {
        Device device = Device.builder().id(1L).name("A").brand("X").state(Device.State.AVAILABLE).build();
        when(repo.findById(1L)).thenReturn(Optional.of(device));

        DeviceDto result = service.getSingleDevice(1L);

        assertEquals("A", result.getName());
        assertEquals(Device.State.AVAILABLE, result.getState());
        verify(repo).findById(1L);
    }

    @Test
    void patchDevice_shouldUpdateFields() {
        Device device = Device.builder().id(1L).name("OldName").brand("OldBrand").state(Device.State.AVAILABLE).build();
        when(repo.findById(1L)).thenReturn(Optional.of(device));
        when(repo.save(any(Device.class))).thenAnswer(i -> i.getArguments()[0]);

        DevicePatchDto patchDto = DevicePatchDto.builder()
                .name("NewName")
                .brand("NewBrand")
                .state(Device.State.IN_USE)
                .build();

        DeviceDto result = service.patchDevice(1L, patchDto);

        assertEquals("NewName", result.getName());
        assertEquals("NewBrand", result.getBrand());
        assertEquals(Device.State.IN_USE, result.getState());
        verify(repo).save(device);
    }

    @Test
    void deleteDevice_shouldThrow_WhenInUse() {
        Device device = Device.builder()
                .id(1L)
                .state(Device.State.IN_USE)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(device));

        assertThrows(IllegalStateException.class,
                () -> service.deleteDevice(1L));

        verify(repo, never()).delete(any());
    }

    @Test
    void deleteDevice_shouldDelete_WhenAvailable() {
        Device device = Device.builder()
                .id(1L)
                .state(Device.State.AVAILABLE)
                .build();

        when(repo.findById(1L)).thenReturn(Optional.of(device));

        service.deleteDevice(1L);

        verify(repo, times(1)).delete(device);
    }

}
