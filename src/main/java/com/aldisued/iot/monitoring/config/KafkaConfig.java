package com.aldisued.iot.monitoring.config;

import com.aldisued.iot.monitoring.exception.SensorNotFoundException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
public class KafkaConfig {

	@Bean
	public DefaultErrorHandler kafkaErrorHandler(
			KafkaTemplate<Object, Object> kafkaTemplate) {

		/*
		todo
		DeadLetterPublishingRecoverer recoverer =
				new DeadLetterPublishingRecoverer(
						kafkaTemplate,
						(record, exception) ->
								new TopicPartition(
										record.topic() + ".DLT",
										record.partition()
								)
				);*/

		FixedBackOff backOff = new FixedBackOff(1000L, 3);
		DefaultErrorHandler errorHandler = new DefaultErrorHandler(backOff);
		errorHandler.addNotRetryableExceptions(SensorNotFoundException.class);

		return errorHandler;
	}
}
