package ricks.springframework.orderapp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ricks.springframework.orderapp.model.User;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
