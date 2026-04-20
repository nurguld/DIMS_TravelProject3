package com.sau.travelpro3.model;
import com.sau.travelpro3.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "users") // Added @Table to avoid clash with reserved "user" keyword in DB (often causes issues in Postgres)
public class user {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String address;
    private String username;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;
    private String imageUrl = "nophoto.jpg";
}