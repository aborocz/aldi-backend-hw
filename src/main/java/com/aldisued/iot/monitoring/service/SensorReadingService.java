package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.SensorReadingDto;
import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.entity.SensorReading;
import com.aldisued.iot.monitoring.entity.SensorType;
import com.aldisued.iot.monitoring.exception.SensorNotFoundException;
import com.aldisued.iot.monitoring.repository.SensorReadingRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class SensorReadingService {

  private final SensorReadingRepository sensorReadingRepository;
  private final SensorRepository sensorRepository;

  public SensorReadingService(SensorReadingRepository sensorReadingRepository,
                              SensorRepository sensorRepository) {
    this.sensorReadingRepository = sensorReadingRepository;
    this.sensorRepository = sensorRepository;
  }

  @Transactional
  public SensorReading saveSensorReading(SensorReadingDto sensorReadingDto) {
    UUID sensorId = sensorReadingDto.sensorId();
    Sensor sensor = sensorRepository.findById(sensorId)
            .orElseThrow(() -> new SensorNotFoundException(sensorId));
    SensorReading sensorReading = new SensorReading(sensorReadingDto.value(), sensorReadingDto.timestamp(), sensor);

    SensorType type = sensor.getType();
    boolean isRuleViolated = type.isRuleViolated(sensorReading);

    if (isRuleViolated) {
      Alert newAlert = new Alert(type.getFormattedMessage(sensorReading.getValue()), sensorReading.getTimestamp(), sensor);
      sensor.getAlerts().add(newAlert);
    }

    sensorReadingRepository.save(sensorReading);
    sensorRepository.save(sensor);
    return sensorReading;
  }

}
