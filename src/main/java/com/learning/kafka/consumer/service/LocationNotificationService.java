package com.learning.kafka.consumer.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning.kafka.consumer.model.DriverLocationModel;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class LocationNotificationService {

    private ObjectMapper objectMapper= new ObjectMapper();

    @KafkaListener(topics = "${kafka.topic.driver-location}", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(ConsumerRecord<String,String> record) {
        try {
            String key=record.key();
            String value=record.value();
            DriverLocationModel driverLocationModel=objectMapper.readValue(value, DriverLocationModel.class);
            System.out.println("Driver Id: "+key+" Location: "+driverLocationModel.toString());
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
