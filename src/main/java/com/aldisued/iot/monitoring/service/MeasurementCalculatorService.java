package com.aldisued.iot.monitoring.service;


import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
public class MeasurementCalculatorService {

  public List<Double> filterByAverageDeviation(List<Double> values, Double deviation) {
    if (deviation <= 0 || deviation >= 1) {
      throw new IllegalArgumentException();
    }
    double average = calculateAverage(values);
    double lowerRange = average - (average * deviation);
    double upperRange = average + (average * deviation);
    return values.stream()
            .filter(number -> number > lowerRange && number < upperRange)
            .toList();
  }

  private double calculateAverage(List<Double> values) {
    DoubleSummaryStatistics doubleSummaryStatistics = values.stream()
            .mapToDouble(Double::doubleValue)
            .summaryStatistics();
    return doubleSummaryStatistics.getAverage();
  }

}
