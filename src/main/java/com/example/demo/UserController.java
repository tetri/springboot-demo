package com.example.demo;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    public User create(@Valid @RequestBody User user) {
        return repository.save(user);
    }

    // READ (todos)
    @GetMapping
    public List<User> getAll() {
        return repository.findAll();
    }

    // READ (por id)
    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @Valid @RequestBody User userData) {
        return repository.findById(id)
                .map(user -> {
                    user.setName(userData.getName());
                    user.setEmail(userData.getEmail());
                    return repository.save(user);
                })
                .orElse(null);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
