package ricks.springframework.orderapp.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ReceiptResponseDTO(
        UUID id,
        UUID orderId,
        String userName,
        LocalDateTime createdAt
) {}
