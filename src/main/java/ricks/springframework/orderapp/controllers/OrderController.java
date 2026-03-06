package ricks.springframework.orderapp.controllers;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ricks.springframework.orderapp.dto.ReceiptResponseDTO;
import ricks.springframework.orderapp.model.Order;
import ricks.springframework.orderapp.services.OrderService;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order saveOrder(@RequestBody Order order){
        return orderService.saveNewOrder(order);
    }

    @GetMapping
    public List<Order> listOrders() {
        return  orderService.listAllOrders();
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrder(@PathVariable("orderId") UUID orderId) {
        return orderService.getOrderById(orderId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{orderId}/receipt")
    public ReceiptResponseDTO getReceipt(@PathVariable UUID orderId) {
        return orderService.getReceiptByOrderId(orderId);
    }

}
