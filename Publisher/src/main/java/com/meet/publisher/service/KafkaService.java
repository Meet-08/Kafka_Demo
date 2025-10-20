package com.meet.publisher.service;

import com.meet.publisher.model.Customer;
import com.meet.publisher.util.AppConstant;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaService {

    private final KafkaTemplate<String, Customer> kafkaTemplate;

    public KafkaService(KafkaTemplate<String, Customer> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public String addCustomerMessage(Customer customer) {
        kafkaTemplate.send(AppConstant.TOPIC_NAME, customer);
        return "Customer message sent to Kafka topic successfully";
    }

}
