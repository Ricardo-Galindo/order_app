package ricks.springframework.orderapp.services;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import ricks.springframework.orderapp.dto.OrderCreatedEvent;
import ricks.springframework.orderapp.dto.ReceiptRequestDTO;
import ricks.springframework.orderapp.dto.ReceiptResponseDTO;
import ricks.springframework.orderapp.model.Item;
import ricks.springframework.orderapp.model.Order;
import ricks.springframework.orderapp.model.User;
import ricks.springframework.orderapp.repositories.OrderRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final UserService userService;
    private final RestTemplate restTemplate;
    private final RabbitTemplate rabbitTemplate;
    @Value("${receipt.service.url}")
    private String receiptServiceUrl;

    @Override
    public Optional<Order> getOrderById(UUID id) {
        return orderRepository.findById(id);
    }

    @Override
    public List<Order> listAllOrders() {
        return orderRepository.findAll();
    }



    @Override
    public Order saveNewOrder(Order order) {

        User user = userService.getUserById(order.getUser().getId())
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado")
                );

        order.setUser(user);

        order.getItems().forEach(item -> item.setOrder(order));

        Order savedOrder = orderRepository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent(
                savedOrder.getId(),
                savedOrder.getUser().getName()
        );

        rabbitTemplate.convertAndSend("order.created.queue", event);

        return savedOrder;

    }



    @Override
    public ReceiptResponseDTO getReceiptByOrderId(UUID orderId) {

        String url = receiptServiceUrl + "/receipts/" + orderId;

        ResponseEntity<ReceiptResponseDTO> response =
                restTemplate.getForEntity(url, ReceiptResponseDTO.class);

        return response.getBody();
    }

    private void sendReceipt(Order order) {


        ReceiptRequestDTO dto = new ReceiptRequestDTO(
                order.getId(),
                order.getUser().getName()
        );

        restTemplate.postForObject(
                "http://localhost:8081/receipts",
                dto,
                Void.class
        );
    }
}
