package ricks.springframework.orderapp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ricks.springframework.orderapp.model.Item;

import java.util.UUID;

public interface ItemRepository extends JpaRepository<Item, UUID> {
}
