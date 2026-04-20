package com.sau.travelpro3.repository;

import com.sau.travelpro3.model.passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface passengerRepository extends JpaRepository<passenger, Long> {
}