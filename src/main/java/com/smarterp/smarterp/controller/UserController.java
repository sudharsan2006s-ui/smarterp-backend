package com.smarterp.smarterp.controller;

import com.smarterp.smarterp.entity.User;
import com.smarterp.smarterp.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

        import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return repository.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        Optional<User> dbUser =
                repository.findByUsername(user.getUsername());

        if (dbUser.isPresent() &&
                dbUser.get().getPassword().equals(user.getPassword())) {

            return "Login Successful";
        }

        return "Invalid Username or Password";
    }
}