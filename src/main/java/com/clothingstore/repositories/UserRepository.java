package com.clothingstore.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.clothingstore.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    // ✅ Find user by email
    Optional<User> findByEmail(String email);

    // ✅ Find user by username
    Optional<User> findByUsername(String username);

    // ✅ Check if email already exists
    boolean existsByEmail(String email);

    // ✅ Find users by first or last name (case-insensitive)
    List<User> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
        String firstName, String lastName
    );

    // ✅ Find users by phone number
    Optional<User> findByPhoneNumber(String phoneNumber);

    // ✅ Find users who have placed at least one order
    @Query("SELECT DISTINCT u FROM User u JOIN u.orders o")
    List<User> findUsersWithOrders();

    // ✅ Optional: Find users by partial email or username (useful for admin dashboards)
    @Query("""
        SELECT u FROM User u
        WHERE LOWER(u.email) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(u.username) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    List<User> searchUsers(@Param("keyword") String keyword);
}
