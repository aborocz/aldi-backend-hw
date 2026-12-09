package com.aldisued.iot.monitoring.config;

import com.aldisued.iot.monitoring.exception.SensorNotFoundException;
import org.apache.kafka.common.TopicPartition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.kafka.support.ExponentialBackOffWithMaxRetries;
import org.springframework.kafka.support.converter.ByteArrayJacksonJsonMessageConverter;
import org.springframework.util.backoff.BackOff;

@Configuration
public class KafkaConfig {

	@Bean
	public DefaultErrorHandler kafkaErrorHandler(
			KafkaTemplate<Object, Object> kafkaTemplate) {

		DeadLetterPublishingRecoverer dlqRecoverer =
				new DeadLetterPublishingRecoverer(
						kafkaTemplate,
						(record, exception) ->
								new TopicPartition(
												record.topic() + "-dlq",
										record.partition()
								)
				);

		BackOff backOff = new ExponentialBackOffWithMaxRetries(5);
		DefaultErrorHandler errorHandler = new DefaultErrorHandler(dlqRecoverer, backOff);
		errorHandler.addNotRetryableExceptions(SensorNotFoundException.class);

		return errorHandler;
	}
	
	@Bean
	public ConcurrentKafkaListenerContainerFactory<String, byte[]>
	kafkaListenerContainerFactory(
					ConsumerFactory<String, byte[]> consumerFactory,
					DefaultErrorHandler errorHandler) {
		ConcurrentKafkaListenerContainerFactory<String, byte[]> factory
						= new ConcurrentKafkaListenerContainerFactory<>();

		factory.setConsumerFactory(consumerFactory);
		factory.setRecordMessageConverter(
						new ByteArrayJacksonJsonMessageConverter()
		);

		factory.setCommonErrorHandler(errorHandler);

		return factory;
	}
}
