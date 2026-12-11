package com.example.Auth_service.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Auth_service.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> 
{
	Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);
}
