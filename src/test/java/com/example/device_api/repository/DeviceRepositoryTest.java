package com.example.device_api.repository;

import com.example.device_api.model.Device;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class DeviceRepositoryTest {

    @Autowired
    private DeviceRepository repository;

    @Test
    void testFindByBrand() {
        Device device = Device.builder()
                .name("Drill")
                .brand("Bosch")
                .state(Device.State.AVAILABLE)
                .creationTime(LocalDateTime.now())
                .build();
        repository.save(device);

        List<Device> devices = repository.findByBrand("Bosch");
        assertFalse(devices.isEmpty());
        assertEquals("Bosch", devices.get(0).getBrand());
    }

    @Test
    void testFindByState() {
        Device device = Device.builder()
                .name("Drill")
                .brand("Bosch")
                .state(Device.State.IN_USE)
                .creationTime(LocalDateTime.now())
                .build();
        repository.save(device);

        List<Device> devices = repository.findByState(Device.State.IN_USE);
        assertFalse(devices.isEmpty());
        assertEquals(Device.State.IN_USE, devices.get(0).getState());
    }
}
