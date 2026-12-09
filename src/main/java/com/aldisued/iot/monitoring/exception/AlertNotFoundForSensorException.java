package com.aldisued.iot.monitoring.exception;

import java.util.UUID;

public class AlertNotFoundForSensorException extends RuntimeException {

  public AlertNotFoundForSensorException(UUID uuid) {
    super("No alert found for sensor: %s".formatted(uuid.toString()));
  }

}
