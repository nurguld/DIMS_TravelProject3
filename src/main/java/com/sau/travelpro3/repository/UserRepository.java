package com.sau.travelpro3.repository;

import com.sau.travelpro3.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository extends JpaRepository<user, Long> {
    user findByUsername(String username);
}