package com.aldisued.iot.monitoring.entity;

import java.util.List;
import java.util.Locale;

public enum SensorType {

  ATMOSPHERIC_PRESSURE("Pressure out of range: %.1f", new LowerLimitSensorRule(950.0), new UpperLimitSensorRule(1050.0)),

  TEMPERATURE("Temperature out of range: %.1f", new LowerLimitSensorRule(-20.0), new UpperLimitSensorRule(40.0)),

  HUMIDITY("Humidity too high: %.1f", new UpperLimitSensorRule(90.0));

  private final List<SensorRule> rules;
  private final String message;

  SensorType(String message, SensorRule... rules) {
    this.message = message;
    this.rules = List.of(rules);
  }

  public boolean isRuleViolated(SensorReading sensorReading) {
    if (rules == null || rules.isEmpty()) {
      return false;
    }

    return rules.stream()
            .anyMatch(rule -> rule.isRuleViolated(sensorReading));
  }

  public String getFormattedMessage(Double value) {
    return String.format(Locale.US, message, value);
  }
}
