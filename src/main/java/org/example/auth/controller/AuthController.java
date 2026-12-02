package org.example.auth.controller;

import jakarta.servlet.http.HttpSession;
import org.example.auth.dto.LoginRequest;
import org.example.auth.dto.RegisterRequest;
import org.example.auth.service.AuthService;
import org.example.user.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/auth/register")
    public String register(RegisterRequest request, HttpSession session) {
        User user = authService.register(request);
        session.setAttribute("userId", user.getId());
        return "redirect:/home";
    }

    @PostMapping("/auth/login")
    public String login(LoginRequest request, HttpSession session) {
        User user = authService.login(request);

        if (user == null) {
            return "redirect:/?error";
        }

        session.setAttribute("userId", user.getId());
        return "redirect:/home";
    }
}