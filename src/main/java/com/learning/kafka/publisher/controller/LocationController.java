package com.learning.kafka.publisher.controller;

import com.learning.kafka.publisher.model.DriverLocation;
import com.learning.kafka.publisher.service.LocationPublisherService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Data
@RestController
@RequestMapping("v1/location")
public class LocationController {

    @Autowired
    private LocationPublisherService locationPublisherService;

    @PostMapping("/updateLocation")
    public String updateDriverLocation(@RequestBody DriverLocation driverLocation)
    {
       locationPublisherService.publishLocation(driverLocation);
       System.out.println("Location Updated Successfully");

      return "Location Update Published Successfully";
    }

}
