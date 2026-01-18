package com.ecommerce.inventory.services;

import com.ecommerce.event.OrderCreateEvent;
import com.ecommerce.event.OrderStatusEvent;
import com.ecommerce.inventory.dtos.CreateOrderDto;
import com.ecommerce.inventory.dtos.OrderItemDto;
import com.ecommerce.inventory.entities.ProductEntity;
import com.ecommerce.inventory.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.weaver.ast.Or;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;
    private final KafkaTemplate<Long, OrderStatusEvent> kafkaTemplate;

    @Value("${kafka.topics.order-status-topic}")
    private String orderStatusTopic;

    public String isOrderValid(OrderCreateEvent event) {

        // 1. Basic validation
        if (event.getItems() == null || event.getItems().isEmpty()) {
            publishStatus(event.getId(), "OUT_OF_STOCK");
            return "OUT_OF_STOCK";
        }

        // 2. Validate each item
        CreateOrderDto createOrderDto = modelMapper.map(event, CreateOrderDto.class);
        for (OrderItemDto item : createOrderDto.getItems()) {

            Optional<ProductEntity> productOpt =
                    productRepository.findByName(item.getProductName());

            if (productOpt.isEmpty()) {
                publishStatus(event.getId(), "OUT_OF_STOCK");
                return "OUT_OF_STOCK";
            }

            ProductEntity product = productOpt.get();

            if (item.getQty()> product.getQty()) {
                publishStatus(event.getId(), "OUT_OF_STOCK");
                return "OUT_OF_STOCK";
            }
            product.setQty(product.getQty() - item.getQty());
            productRepository.save(product);
        }

        // 3. Everything is valid
        publishStatus(event.getId(), "FULFILLED");
        return "FULFILLED";
    }

    private void publishStatus(Long orderId, String status) {
        OrderStatusEvent orderStatusEvent = new OrderStatusEvent();
        orderStatusEvent.setOrderId(orderId);
        orderStatusEvent.setStatus(status);

        kafkaTemplate.send(orderStatusTopic, orderId, orderStatusEvent);
    }

}
