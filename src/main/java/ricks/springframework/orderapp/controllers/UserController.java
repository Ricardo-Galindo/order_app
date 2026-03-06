package ricks.springframework.orderapp.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ricks.springframework.orderapp.model.User;
import ricks.springframework.orderapp.services.UserService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;


    @PostMapping("")
    public ResponseEntity saveUser(@RequestBody User user){
        userService.saveNewUser(user);
        return new ResponseEntity(HttpStatus.CREATED);
    }

    @GetMapping("/{userId}")
    public Optional<User> getUserById(@PathVariable("userId")UUID userId) {

        return userService.getUserById(userId);
    }

    @GetMapping
    public List<User> listUsers() {
        return userService.listAllUsers();
    };

}
