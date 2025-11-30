package com.example.device_api.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;


import java.time.LocalDateTime;


@Entity
@Table(name = "device")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Device {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String brand;

    @Enumerated(EnumType.STRING)
    private State state;

    @Column(name = "creation_time", updatable = false)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private LocalDateTime creationTime;

    // This will ensure creatingTime is never null and not required in DTOs.
    @PrePersist
    protected void onCreate() {
        this.creationTime = LocalDateTime.now();
    }

    public enum State {
        AVAILABLE,
        IN_USE,
        INACTIVE;

        @JsonCreator
        public static State fromString(String value) {
            if (value == null) return null;
            String normalized = value.trim()
                    .replace("-", "_")
                    .replace(" ", "_")
                    .toUpperCase();
            return State.valueOf(normalized);
        }
    }
}
