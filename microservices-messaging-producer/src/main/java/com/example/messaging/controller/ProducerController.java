package com.example.messaging.controller;

import com.example.messaging.dto.User;
import com.example.messaging.service.ProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ProducerController {

    @Autowired
    private ProducerService producerService;

    @PostMapping("/produce")
    public String produce(@RequestBody User user) {
        producerService.sendMessage(user);
        return "Message sent to RabbitMQ successfully";
    }
}
