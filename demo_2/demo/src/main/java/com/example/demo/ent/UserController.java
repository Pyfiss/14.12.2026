package com.example.demo.ent;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    //@Autowired
    //private UserRepository repository;


   /* public UserController(UserRepository repository) {
        this.repository = repository;
    }*/

    /*@PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody User user) {
        if (repository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("email already exists: " + user.getEmail());
        }
        return repository.save(user);
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("user not found: " + id));
    }

    @GetMapping
    public List<User> getAll() {
        return repository.findAll();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }*/
}