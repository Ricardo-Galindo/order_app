package ricks.springframework.orderapp.services;

import ricks.springframework.orderapp.dto.ReceiptResponseDTO;
import ricks.springframework.orderapp.model.Order;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrderService {

    Optional<Order> getOrderById(UUID id);

    List<Order> listAllOrders();

    Order saveNewOrder(Order order);

    ReceiptResponseDTO getReceiptByOrderId(UUID orderId);

}
