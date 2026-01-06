package com.example.messaging.consumer.service;

import com.example.messaging.consumer.model.User;
import com.example.messaging.consumer.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ConsumerService {

    @Autowired
    private UserRepository userRepository;

    @RabbitListener(queues = "${spring.rabbitmq.queue}")
    public void receivedMessage(User user) {
        log.info("Received Message From RabbitMQ: {}", user);
        userRepository.save(user);
        log.info("Persisted User to DB: {}", user);
    }
}
