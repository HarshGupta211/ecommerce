package org.inventoryservice.service.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.inventoryservice.entity.Inventory;
import org.inventoryservice.repository.InventoryRepository;
import org.springframework.stereotype.Component;
import org.springframework.kafka.annotation.KafkaListener;

@Component
@RequiredArgsConstructor
@Slf4j
public class ProductEventConsumer {
    private final InventoryRepository inventoryRepository;

    @KafkaListener(
            topics = "product-events",
            groupId = "inventory-service"
    )
    public void consume(ProductCreatedEvent event){
        log.info("Received product event: {}", event);
        Inventory inventory =
                Inventory.builder()
                        .productId(event.productId())
                        .quantity(10)
                        .build();

        inventoryRepository.save(inventory);

        System.out.println("Inventory created for product " + event.productId());
    }

}
