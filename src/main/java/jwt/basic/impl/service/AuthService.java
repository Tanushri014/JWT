package jwt.basic.impl.service;

import java.util.List;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import jwt.basic.impl.dto.AuthResponse;
import jwt.basic.impl.dto.LoginRequest;
import jwt.basic.impl.dto.RegisterRequest;
import jwt.basic.impl.dto.UserResponse;
import jwt.basic.impl.entity.Role;
import jwt.basic.impl.entity.User;
import jwt.basic.impl.exception.DuplicateResourceException;
import jwt.basic.impl.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional
    public AuthResponse register(RegisterRequest req) {
        String email = req.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new DuplicateResourceException("Email is already registered");   // 409
        }

        User u = new User();
        u.setName(req.getName());
        u.setPhoneNumber(req.getPhoneNumber());
        u.setEmail(email);
        u.setPassword(passwordEncoder.encode(req.getPassword()));   // BCrypt hash
        u.setRole(Role.USER);                                       // always USER

        User saved = userRepository.save(u);
        String token = jwtService.generateToken(saved.getEmail(), saved.getRole());
        return new AuthResponse(token, "Bearer", saved.getEmail(), saved.getRole().name());
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest req) {
        String email = req.getEmail().trim().toLowerCase();

        // same message for "no such user" and "wrong password" so attackers can't tell which
        User u = userRepository.findByEmail(email)
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));

        if (!passwordEncoder.matches(req.getPassword(), u.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");     // 401
        }

        String token = jwtService.generateToken(u.getEmail(), u.getRole());
        return new AuthResponse(token, "Bearer", u.getEmail(), u.getRole().name());
    }

    @Transactional(readOnly = true)
    public UserResponse getProfile(String email) {
        User u = userRepository.findByEmail(email)
                .orElseThrow(() -> new BadCredentialsException("User not found"));
        return toResponse(u);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().map(this::toResponse).toList();
    }

    private UserResponse toResponse(User u) {
        return new UserResponse(u.getId(), u.getName(), u.getPhoneNumber(),
                u.getEmail(), u.getRole().name());
    }
}