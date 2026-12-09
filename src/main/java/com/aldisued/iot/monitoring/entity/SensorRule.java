package com.aldisued.iot.monitoring.entity;

public interface SensorRule {

  boolean isRuleViolated(SensorReading sensorReading);

}
