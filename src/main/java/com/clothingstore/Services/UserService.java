package com.clothingstore.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.clothingstore.models.User;
import com.clothingstore.repositories.UserRepository;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // ✅ Add this

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder; // ✅ Injected
    }

    /** ✅ Create or update a user */
    public User saveUser(User user) {
        // Encode password only if it’s new or not already hashed
        if (user.getPassword() != null && !user.getPassword().startsWith("$2a$")) {
            user.setPassword(passwordEncoder.encode(user.getPassword())); // ✅ Fix
        }
        return userRepository.save(user);
    }

    /** ✅ Find user by UUID */
    public Optional<User> getUserById(UUID id) {
        return userRepository.findById(id);
    }

    /** ✅ Get all users */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /** ✅ Find user by email */
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    /** ✅ Find user by username */
    public Optional<User> getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    /** ✅ Search users by first or last name */
    public List<User> searchUsersByName(String keyword) {
        return userRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(keyword, keyword);
    }

    /** ✅ Delete user by UUID */
    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }

    /** ✅ Get users who have placed at least one order */
    public List<User> getUsersWithOrders() {
        return userRepository.findUsersWithOrders();
    }
}
