package com.ecommerce.inventory.consumers;

import com.ecommerce.event.OrderCreateEvent;
import com.ecommerce.inventory.services.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderCreatedConsumer {

    private final ProductService productService;

    @KafkaListener(topics = "order-created-topic")
    public void orderCreatedKafkaConsumer(OrderCreateEvent orderCreateEvent){
        log.info("orderCreateEvent: {}", orderCreateEvent);
        String isValid = productService.isOrderValid(orderCreateEvent);
        log.info("isValid: {}", isValid);
    }
}
