package com.aldisued.iot.monitoring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.ServletContextRequestLoggingFilter;

@Configuration
public class WebConfig {

  @Bean
  public ServletContextRequestLoggingFilter loggingFilter() {
    ServletContextRequestLoggingFilter filter = new ServletContextRequestLoggingFilter();
    filter.setIncludeQueryString(true);
    return new ServletContextRequestLoggingFilter();
  }

}
