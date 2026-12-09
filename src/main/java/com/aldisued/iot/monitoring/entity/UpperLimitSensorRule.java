package com.aldisued.iot.monitoring.entity;

public class UpperLimitSensorRule implements SensorRule {

  private final double limit;

  public UpperLimitSensorRule(double limit) {
    this.limit = limit;
  }

  @Override
  public boolean isRuleViolated(SensorReading sensorReading) {
    return sensorReading.getValue() > limit;
  }

}
