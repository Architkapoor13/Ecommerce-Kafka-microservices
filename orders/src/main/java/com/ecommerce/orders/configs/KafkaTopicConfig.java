package com.ecommerce.orders.configs;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Value("${kafka.topics.order-created-topic}")
    private String orderCreatedTopic;

    @Bean
    public NewTopic createOrderCreatedTopic(){
        return new NewTopic(orderCreatedTopic, 3, (short) 1);
    }
}
