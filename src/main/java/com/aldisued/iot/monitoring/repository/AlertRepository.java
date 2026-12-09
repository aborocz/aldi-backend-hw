package com.aldisued.iot.monitoring.repository;

import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.entity.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface AlertRepository extends JpaRepository<Alert, String> {

  @Query(value = """
          SELECT a
          FROM Alert a
          WHERE a.sensor = :sensor
          ORDER BY a.timestamp DESC
          LIMIT 1
          """)
  Optional<Alert> findLatestBySensorId(Sensor sensor);

}
