package ricks.springframework.orderapp.services;

import ricks.springframework.orderapp.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserService {

    Optional<User> getUserById(UUID id);

    List<User> listAllUsers();

    User saveNewUser(User user);

}
