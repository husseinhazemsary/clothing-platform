package com.clothingstore.services;

import com.clothingstore.models.User;
import com.clothingstore.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // creating or updating a user
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // finding by id
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // finding all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // searching by email
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // searching by username
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // searching users by name
    public List<User> searchUsersByName(String keyword) {
        return userRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(keyword, keyword);
    }

    // delete a user
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // finding users with at least one order
    public List<User> getUsersWithOrders() {
        return userRepository.findUsersWithOrders();
    }
}
