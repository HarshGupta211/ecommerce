package org.inventoryservice.service.kafka;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductCreatedEvent (
    UUID productId,
    String name,
    BigDecimal price,
    UUID categoryId,
    String categoryName
) {}
