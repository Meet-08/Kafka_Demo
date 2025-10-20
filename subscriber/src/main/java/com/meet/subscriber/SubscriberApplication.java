package com.meet.subscriber;

import com.meet.subscriber.util.AppConstant;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

@SpringBootApplication
public class SubscriberApplication {

    public static void main(String[] args) {
        SpringApplication.run(SubscriberApplication.class, args);
    }

    @KafkaListener(topics = AppConstant.TOPIC_NAME, groupId = "group_id")
    public void subscribeMessage(String customer) {
        System.out.println("Customer message received from Kafka topic: ");
        System.out.println(customer);
    }

}
