package com.aldisued.iot.monitoring.exception;

import java.util.UUID;

public class SensorNotFoundException extends RuntimeException {

  private final UUID sensorId;

  public SensorNotFoundException(UUID sensorId) {
    super("Sensor not found with id: %s".formatted(sensorId.toString()));
    this.sensorId = sensorId;
    }

  public UUID getSensorId() {
    return this.sensorId;
  }
}
