package jwt.basic.impl.configuration;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import jwt.basic.impl.entity.Role;
import jwt.basic.impl.entity.User;
import jwt.basic.impl.repository.UserRepository;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        createIfMissing("Admin", "admin@example.com", "admin12345", Role.ADMIN);
        createIfMissing("Tanushri", "tanushri@example.com", "user12345", Role.USER);
    }

    private void createIfMissing(String name, String email, String rawPassword, Role role) {
        if (userRepository.existsByEmail(email)) {
            return;
        }
        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPassword(passwordEncoder.encode(rawPassword));
        u.setRole(role);
        userRepository.save(u);
        System.out.println(role + " user created: " + email);
    }
}