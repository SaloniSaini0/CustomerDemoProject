package com.pearl.hrms.controller;

import com.pearl.hrms.jwt.CustomerJWT;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> request) {

        // Demo credentials (replace with DB later)
        if ("admin".equals(request.get("username")) &&
                "admin123".equals(request.get("password"))) {

            String token = CustomerJWT.generateToken(request.get("username"));
            return ResponseEntity.ok(Map.of("token", token));
        }

        return ResponseEntity.status(401)
                .body(Map.of("error", "Invalid credentials"));
    }
}

