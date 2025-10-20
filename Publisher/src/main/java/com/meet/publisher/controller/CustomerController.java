package com.meet.publisher.controller;

import com.meet.publisher.model.Customer;
import com.meet.publisher.service.KafkaService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {

    private final KafkaService kafkaService;

    CustomerController(KafkaService kafkaService) {
        this.kafkaService = kafkaService;
    }

    @PostMapping("/add-customer")
    public String addCustomer(@RequestBody Customer customer) {
        return kafkaService.addCustomerMessage(customer);
    }
}
