package com.sau.travelpro3.controller;

import com.sau.travelpro3.enums.Role;
import com.sau.travelpro3.model.user;
import com.sau.travelpro3.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public HomeController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/")
    public String home() {
        return "index"; // Assuming there is an index.html in templates mapping to /
    }

    @GetMapping("/login")
    public String login() {
        return "login"; // Resolves to templates/login.html
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("user", new user());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute user user, Model model) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.USER); // Default newly registered users to normal USER
        user.setImageUrl("nophoto.jpg");
        userRepository.save(user);
        return "redirect:/login?registered";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied"; // Resolves to templates/access-denied.html
    }

    @GetMapping("/logout")
    public String logout() {
        return "logout"; // Resolves to templates/logout.html
    }
}
