package com.smartexpense.smartExpense.controller;

import com.smartexpense.smartExpense.model.User;
import com.smartexpense.smartExpense.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }

    // ======== REST API ========
    @PostMapping("/api/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        User savedUser = userService.register(user);
        return ResponseEntity.ok(savedUser);
    }

    // ======== Thymeleaf Views ========
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register"; // src/main/resources/templates/register.html
    }

    @PostMapping("/register")
    public String registerUserForm(@ModelAttribute("user") User user, Model model) {
        userService.register(user);
        model.addAttribute("message", "Registration successful! Please login.");
        return "login";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // src/main/resources/templates/login.html
    }

}
