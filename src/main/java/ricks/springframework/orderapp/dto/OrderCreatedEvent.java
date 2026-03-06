package ricks.springframework.orderapp.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

public record OrderCreatedEvent(
        UUID orderId,
        String userName
) {}
