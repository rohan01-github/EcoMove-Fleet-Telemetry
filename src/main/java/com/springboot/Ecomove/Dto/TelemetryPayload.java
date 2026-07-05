package com.springboot.Ecomove.Dto;

public record TelemetryPayload (
    String vehicleId,
    long timestamp,
    double latitude,
    double longitude,
    double speedKph,
    double batteryLevelPercent,
    double batteryTemperatureCelsius
) {}
