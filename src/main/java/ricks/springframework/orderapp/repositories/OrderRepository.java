package ricks.springframework.orderapp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ricks.springframework.orderapp.model.Order;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
}
