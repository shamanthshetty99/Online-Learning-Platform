package com.learnforge.controller;

import com.learnforge.model.User;
import com.learnforge.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

/**
 * Handles email signup/login + Google OAuth token verification.
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired private AuthService authService;

    /** POST /api/auth/signup */
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest req) {
        try {
            User user = authService.signup(req.getName(), req.getEmail(), req.getPassword());
            return ResponseEntity.status(HttpStatus.CREATED).body(authService.buildTokenResponse(user));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /** POST /api/auth/login */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        try {
            User user = authService.login(req.getEmail(), req.getPassword());
            return ResponseEntity.ok(authService.buildTokenResponse(user));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    /** POST /api/auth/google  — verify Google ID token, create/find user */
    @PostMapping("/google")
    public ResponseEntity<?> googleAuth(@RequestBody GoogleRequest req) {
        try {
            User user = authService.verifyGoogleToken(req.getIdToken());
            return ResponseEntity.ok(authService.buildTokenResponse(user));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Google token");
        }
    }

    static class SignupRequest {
        private String name, email, password;
        public String getName(){return name;}public void setName(String n){this.name=n;}
        public String getEmail(){return email;}public void setEmail(String e){this.email=e;}
        public String getPassword(){return password;}public void setPassword(String p){this.password=p;}
    }
    static class LoginRequest {
        private String email, password;
        public String getEmail(){return email;}public void setEmail(String e){this.email=e;}
        public String getPassword(){return password;}public void setPassword(String p){this.password=p;}
    }
    static class GoogleRequest {
        private String idToken;
        public String getIdToken(){return idToken;}public void setIdToken(String t){this.idToken=t;}
    }
}
