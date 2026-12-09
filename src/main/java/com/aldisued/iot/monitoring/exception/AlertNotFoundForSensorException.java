package com.aldisued.iot.monitoring.exception;

import java.util.UUID;

public class AlertNotFoundForSensorException extends RuntimeException {

  private final UUID sensorId;

  public AlertNotFoundForSensorException(UUID sensorId) {
    super("No alert found for sensor: %s".formatted(sensorId.toString()));
    this.sensorId = sensorId;
  }

  public UUID getSensorId() {
    return sensorId;
  }
}
