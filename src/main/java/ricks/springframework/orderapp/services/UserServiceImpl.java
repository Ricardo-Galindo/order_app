package ricks.springframework.orderapp.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ricks.springframework.orderapp.model.User;
import ricks.springframework.orderapp.repositories.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;


    @Override
    public Optional<User> getUserById(UUID id) {
        return userRepository.findById(id);
    }

    @Override
    public List<User> listAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User saveNewUser(User user) {
        return userRepository.save(user);
    }
}
