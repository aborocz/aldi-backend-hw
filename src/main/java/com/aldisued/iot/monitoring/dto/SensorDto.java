package com.aldisued.iot.monitoring.dto;

import com.aldisued.iot.monitoring.entity.SensorType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record SensorDto(
        @NotEmpty
        @NotBlank
        String name,
        SensorType type
) {
}
