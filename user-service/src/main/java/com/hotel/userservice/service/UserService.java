package com.hotel.userservice.service;

import com.hotel.userservice.entity.User;
import com.hotel.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User getUserById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }

    public User saveUser(User user) {
        return repository.save(user);
    }

    public User updateUser(Long id, User user) {
        User existing = getUserById(id);

        existing.setFullName(user.getFullName());
        existing.setEmail(user.getEmail());
        existing.setPhone(user.getPhone());

        return repository.save(existing);
    }

    public void deleteUser(Long id) {
        repository.delete(getUserById(id));
    }
}