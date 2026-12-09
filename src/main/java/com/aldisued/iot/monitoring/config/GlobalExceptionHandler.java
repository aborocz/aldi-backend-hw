package com.aldisued.iot.monitoring.config;

import com.aldisued.iot.monitoring.exception.AlertNotFoundForSensorException;
import com.aldisued.iot.monitoring.exception.SensorNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	@ExceptionHandler(SensorNotFoundException.class)
	public ResponseEntity<String> handleSensorNotFoundException(
			SensorNotFoundException ex
	) {
		// not found exposes info that is not intended, bad request instead could be better?

		logger.warn("Sensor entity not found: {}", ex.getSensorId());

		return ResponseEntity.notFound()
				.build();
	}

	@ExceptionHandler(AlertNotFoundForSensorException.class)
	public ResponseEntity<String> handleSensorNotFoundException(
					AlertNotFoundForSensorException ex
	) {
		// not found exposes info that is not intended, bad request instead could be better?

		logger.warn("Sensor entity not found: {}", ex.getSensorId());

		return ResponseEntity.notFound()
						.build();
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidation(
			MethodArgumentNotValidException ex
	) {
		logger.warn("Invalid payload");
		return ResponseEntity.badRequest().build();
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, String>> handleDataIntegrityViolation(
			DataIntegrityViolationException ex) {

		Throwable cause = ex.getCause();

		if (cause instanceof org.hibernate.exception.ConstraintViolationException cve) {

			String constraintName = cve.getConstraintName();

			if ("ux_sensor_name".equalsIgnoreCase(constraintName)) {
				logger.warn("Constrain violated: {}", constraintName);
				return ResponseEntity.status(HttpStatus.CONFLICT)
						.body(Map.of("message", "Sensor with name already exists."));
			}
		}

		return ResponseEntity.badRequest().build();
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleException(Exception ex) {
		logger.error("Unexpected error occurred", ex);
		return ResponseEntity.internalServerError().build();
	}

}

