package jwt.basic.impl.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import jwt.basic.impl.dto.UserResponse;
import jwt.basic.impl.service.AuthService;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {

    private final AuthService authService;

    // USER or ADMIN: own profile
    @GetMapping("/user/profile")
    public ResponseEntity<UserResponse> profile(Authentication authentication) {
        return ResponseEntity.ok(authService.getProfile(authentication.getName()));
    }

    // USER or ADMIN
    @GetMapping("/user/welcome")
    public ResponseEntity<String> userWelcome(Authentication authentication) {
        return ResponseEntity.ok("Hello " + authentication.getName() + ", you have user access.");
    }

    // ADMIN only (403 for a USER token)
    @GetMapping("/admin/welcome")
    public ResponseEntity<String> adminWelcome(Authentication authentication) {
        return ResponseEntity.ok("Hello " + authentication.getName() + ", you have admin access.");
    }

    // ADMIN only: list all users (no passwords in the response)
    @GetMapping("/admin/users")
    public ResponseEntity<List<UserResponse>> allUsers() {
        return ResponseEntity.ok(authService.getAllUsers());
    }
}