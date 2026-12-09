package com.aldisued.iot.monitoring.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * A converter used for converting a string to UUID type. Typically, will be used when a UUID type is set for a parameter on a Controller.
 */
@Component
public class StringToUuidConverter implements Converter<String, UUID> {

  @Override
  public UUID convert(String source) {
    try {
      return UUID.fromString(source);
    } catch (IllegalArgumentException e) {
      return null;
    }
  }

}
