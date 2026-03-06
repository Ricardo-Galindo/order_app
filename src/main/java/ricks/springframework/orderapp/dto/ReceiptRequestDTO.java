package ricks.springframework.orderapp.dto;

import java.util.UUID;

public record ReceiptRequestDTO(UUID orderId, String userName) {

}
