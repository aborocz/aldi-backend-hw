package com.aldisued.iot.monitoring.entity;

public class LowerLimitSensorRule implements SensorRule {

  private final double limit;

  public LowerLimitSensorRule(double limit) {
    this.limit = limit;
  }

  @Override
  public boolean isRuleViolated(SensorReading sensorReading) {
    return sensorReading.getValue() < limit;
  }

}
