package com.example.device_api.service;

import com.example.device_api.dto.DeviceDto;
import com.example.device_api.dto.DevicePatchDto;
import com.example.device_api.dto.DeviceRequestDto;
import com.example.device_api.exception.DeviceNotFoundException;
import com.example.device_api.exception.InvalidDeviceStateException;
import com.example.device_api.exception.ResourceNotFoundException;
import com.example.device_api.mapper.DeviceMapper;
import com.example.device_api.model.Device;
import com.example.device_api.repository.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of {@link DeviceService} that provides business logic
 * for managing devices, including create, read, update, partial update,
 * delete, and filtering by brand or state.
 */
@Service
@RequiredArgsConstructor
public class DeviceServiceImpl implements DeviceService {

    private final DeviceRepository repository;
    private final DeviceMapper mapper;

    /**
     * Creates a new device in the system.
     *
     * @param deviceDto the DTO containing device information
     * @return the created {@link DeviceDto}
     * @throws InvalidDeviceStateException if the device state is null
     */
    @Override
    public DeviceDto createDevice(DeviceRequestDto deviceDto) {

        if (deviceDto.getState() == null) {
            throw new InvalidDeviceStateException("Device state cannot be null");
        }

        // Use mapper to convert DTO -> Entity
        Device device = mapper.toEntity(deviceDto);
        device.setCreationTime(LocalDateTime.now()); // set creation time

        Device saved = repository.save(device);
        return mapper.toDto(saved);
    }

    /**
     * Retrieves a single device by its ID.
     *
     * @param id the device ID
     * @return the {@link DeviceDto} corresponding to the device
     * @throws ResourceNotFoundException if the device does not exist
     */
    @Override
    public DeviceDto getSingleDevice(Long id) {
        Device device = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Device not Found"));
        return mapper.toDto(device);
    }

    /**
     * Retrieves all devices in the system.
     *
     * @return a list of {@link DeviceDto}
     */
    @Override
    public List<DeviceDto> getAllDevices() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves devices filtered by brand.
     *
     * @param brand the brand to filter by
     * @return a list of {@link DeviceDto} matching the brand
     */
    @Override
    public List<DeviceDto> getDevicesByBrand(String brand) {
        return repository.findByBrand(brand).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves devices filtered by state.
     *
     * @param state the state to filter by
     * @return a list of {@link DeviceDto} matching the state
     */
    @Override
    public List<DeviceDto> getDevicesByState(Device.State state) {
        return repository.findByState(state).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Deletes a device by its ID.
     *
     * @param id the device ID
     * @throws ResourceNotFoundException if the device does not exist
     * @throws IllegalStateException if the device is currently IN_USE
     */
    @Override
    public void deleteDevice(Long id) {
        Device device = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Device not found"));
        if (device.getState() == Device.State.IN_USE) {
            throw new IllegalStateException("Can not delete device in use");
        }
        repository.delete(device);
    }

    /**
     * Partially updates an existing device.
     * Only non-null fields from the {@link DevicePatchDto} will be updated.
     *
     * @param id       the device ID
     * @param patchDto the DTO containing fields to update
     * @return the updated {@link DeviceDto}
     * @throws DeviceNotFoundException if the device does not exist
     * @throws IllegalStateException if the device is currently IN_USE
     */
    @Override
    public DeviceDto patchDevice(Long id, DevicePatchDto patchDto) {
        Device device = repository.findById(id)
                .orElseThrow(() -> new DeviceNotFoundException("Device not found for id: " + id));

        if (device.getState() == Device.State.IN_USE) {
            throw new IllegalStateException("Cannot update device while it is IN_USE");
        }

        if (patchDto.getName() != null) device.setName(patchDto.getName());
        if (patchDto.getBrand() != null) device.setBrand(patchDto.getBrand());
        if (patchDto.getState() != null) device.setState(patchDto.getState());

        Device updated = repository.save(device);
        return mapper.toDto(updated);
    }
}