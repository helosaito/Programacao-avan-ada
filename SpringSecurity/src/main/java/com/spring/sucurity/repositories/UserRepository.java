package com.spring.sucurity.repositories;

import com.spring.sucurity.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRepository extends JpaRepository<User, Long> {

    UserDetails findByidLogin(String role);
}
