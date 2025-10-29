
package com.example.ridefare.controller;

import com.example.ridefare.model.User;
import com.example.ridefare.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping({"/", "/home"})
    public String home(HttpSession session, Model model) {
        model.addAttribute("username", session.getAttribute("username"));
        return "home";
    }

    @GetMapping("/register")
    public String registerForm() { return "register"; }

    @PostMapping("/register")
    public String register(@RequestParam String username, @RequestParam String password, Model model) {
        if (userRepository.findByUsername(username).isPresent()) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }
        User u = new User(username, password); // no hashing per request
        userRepository.save(u);
        model.addAttribute("success", "Registered successfully. Please login.");
        return "login";
    }

    @GetMapping("/login")
    public String loginForm() { return "login"; }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpSession session, Model model) {
        var opt = userRepository.findByUsername(username);
        if (opt.isEmpty() || !opt.get().getPassword().equals(password)) {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
        session.setAttribute("userId", opt.get().getId());
        session.setAttribute("username", opt.get().getUsername());
        return "redirect:/estimate";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/home";
    }
}
