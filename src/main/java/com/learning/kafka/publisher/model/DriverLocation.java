package com.learning.kafka.publisher.model;

import lombok.Data;

@Data
public class DriverLocation {
    private String driverId;
    private double latitude;
    private double longitude;
    private long timestamp;
}
