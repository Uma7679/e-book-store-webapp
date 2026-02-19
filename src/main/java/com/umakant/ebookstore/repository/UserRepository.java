package com.umakant.ebookstore.repository;

import com.umakant.ebookstore.model.Book;
import com.umakant.ebookstore.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findUserByEmail(String email);
    Boolean existsByEmail(String email);
    UserDetails findByUsername(String username);
}
