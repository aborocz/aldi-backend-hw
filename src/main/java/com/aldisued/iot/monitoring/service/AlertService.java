package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.AlertDto;
import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.exception.AlertNotFoundForSensorException;
import com.aldisued.iot.monitoring.exception.SensorNotFoundException;
import com.aldisued.iot.monitoring.repository.AlertRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.UUID;

@Service
public class AlertService {

  private final AlertRepository alertRepository;
  private final SensorRepository sensorRepository;
  private final KafkaTemplate<String, AlertDto> kafkaTemplate;
  private final TransactionTemplate transactionTemplate;

  public AlertService(AlertRepository alertRepository, SensorRepository sensorRepository,
                      KafkaTemplate<String, AlertDto> kafkaTemplate, PlatformTransactionManager transactionTemplate) {
    this.alertRepository = alertRepository;
    this.sensorRepository = sensorRepository;
    this.kafkaTemplate = kafkaTemplate;
    this.transactionTemplate = new TransactionTemplate(transactionTemplate);
  }

  @Transactional
  public Alert saveAlert(AlertDto alertDto) {

    Alert alert = transactionTemplate.execute(new TransactionCallback<Alert>() {
      @Override
      public @Nullable Alert doInTransaction(TransactionStatus status) {
        UUID sensorId = alertDto.sensorId();
        Sensor sensor = sensorRepository.findById(sensorId)
                .orElseThrow(() -> new SensorNotFoundException(sensorId));
        Alert alert = new Alert(alertDto.message(), alertDto.timestamp(), sensor);
        alertRepository.save(alert);
        return alert;
      }
    });

    kafkaTemplate.send("alerts", alertDto);

    return alert;
  }

  @Transactional
  public AlertDto findLastAlertBySensorId(UUID sensorId) {
    Sensor sensor = sensorRepository.findById(sensorId)
            .orElseThrow(() -> new SensorNotFoundException(sensorId));
    Alert latestBySensorId = alertRepository.findLatestBySensorId(sensor)
            .orElseThrow(() -> new AlertNotFoundForSensorException(sensorId));
    return new AlertDto(sensorId, latestBySensorId.getMessage(), latestBySensorId.getTimestamp());
  }
}
