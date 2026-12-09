package com.aldisued.iot.monitoring.exception;

import java.util.UUID;

public class SensorNotFoundException extends RuntimeException {

    public SensorNotFoundException(UUID uuid) {
        super("Sensor not found with id: %s".formatted(uuid.toString()));
    }

}
