package com.jmteamconsulting.sgps.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jmteamconsulting.sgps.model.entity.User;
import com.jmteamconsulting.sgps.service.UserService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api/v1")
public class SessionController {
    @Autowired
    UserService userService;

    @PostMapping(path = "login")
    public ResponseEntity<String> login(HttpServletResponse response, @RequestParam(name = "email") String email, @RequestParam(name = "password") String password) {
        String token = userService.authenticateUser(email, password);

        if (token == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        Cookie cookie = new Cookie("SGPS_SESSION_TOKEN", token);
        cookie.setMaxAge(3600); // Una hora en segundos
        //cookie.setSecure(true);
        //cookie.setHttpOnly(true);
        cookie.setPath("/");
        response.addCookie(cookie);

        return ResponseEntity.noContent().build();
    }

    @GetMapping(path = "logout")
    @PostMapping(path = "logout")
    public ResponseEntity<String> logout(HttpServletResponse response) {
        Cookie cookie = new Cookie("SGPS_SESSION_TOKEN", "");
        cookie.setMaxAge(0);
        cookie.setPath("/");
        response.addCookie(cookie);

        return ResponseEntity.noContent().build();
    }

    @GetMapping(path = "user/{id}")
    public ResponseEntity<User> getUserById(@CookieValue(value = "SGPS_SESSION_TOKEN", required = false) String token, @PathVariable(name = "id") Long id) {
        if (token == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        return ResponseEntity.ok(userService.findById(id).orElse(null));
    }
}
