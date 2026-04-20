package com.sau.travelpro3.repository;

import com.sau.travelpro3.model.travel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface travelRepository extends JpaRepository<travel, Long> {
}