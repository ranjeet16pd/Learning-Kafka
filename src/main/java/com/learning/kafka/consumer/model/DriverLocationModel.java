package com.learning.kafka.consumer.model;

import lombok.Data;

@Data
public class DriverLocationModel {
    private String driverId;
    private double latitude;
    private double longitude;
    private long timestamp;
}
