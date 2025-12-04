package com.sms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sms.entity.User;
import com.sms.repo.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    // Constructor injection  
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Create
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // Read One
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    // Read All
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Update
    public User updateUser(Long id, User updated) {
        User existing = getUserById(id);

        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setBio(updated.getBio());

        return userRepository.save(existing);
    }

    // Delete
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}