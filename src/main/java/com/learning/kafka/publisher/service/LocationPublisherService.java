package com.learning.kafka.publisher.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning.kafka.publisher.model.DriverLocation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class LocationPublisherService {

    @Value("${kafka.topic.driver-location}")
    private String topicName;

    @Autowired
    private KafkaTemplate<String,String> kafkaTemplate;

    private final ObjectMapper mapper = new ObjectMapper();

    public void publishLocation(DriverLocation driverLocation){
        try{
            String key= driverLocation.getDriverId();
            String Value=mapper.writeValueAsString(driverLocation);
            kafkaTemplate.send(topicName,key,Value);
        }catch (Exception e){
            e.printStackTrace();
        }
    }


}
