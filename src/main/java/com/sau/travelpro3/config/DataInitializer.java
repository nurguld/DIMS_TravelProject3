package com.sau.travelpro3.config;

import com.sau.travelpro3.enums.Role;
import com.sau.travelpro3.model.user;
import com.sau.travelpro3.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // 'admin' kullanıcısı yoksa oluştur
        if (userRepository.findByUsername("admin") == null) {
            user admin = new user();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setName("System Administrator");
            admin.setAddress("System Localhost");

            // HATA 1: Role enum'ında ADMIN olduğundan emin ol
            admin.setRole(Role.ADMIN);

            admin.setImageUrl("nophoto.jpg");


            userRepository.save(admin);

            System.out.println("Default admin user created: admin / admin123");
        }
    }
}