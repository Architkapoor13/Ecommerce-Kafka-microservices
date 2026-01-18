package com.ecommerce.inventory.configs;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Value("${kafka.topics.order-status-topic}")
    private String orderStatusTopic;

    @Bean
    public NewTopic createOrderCreatedTopic(){
        return new NewTopic(orderStatusTopic, 3, (short) 1);
    }
}
