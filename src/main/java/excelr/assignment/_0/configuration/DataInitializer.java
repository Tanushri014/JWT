package excelr.assignment._0.configuration;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

import excelr.assignment._0.entity.User;
import excelr.assignment._0.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        // Create ADMIN user
        if (userRepository.findByUserName("admin").isEmpty()) {

            User admin = new User();

            admin.setUserName("admin");
            admin.setUserPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");

            userRepository.save(admin);

            System.out.println("Admin user created successfully!");
        }

        // Create NORMAL USER
        if (userRepository.findByUserName("tanushri").isEmpty()) {

            User user = new User();

            user.setUserName("tanushri");
            user.setUserPassword(passwordEncoder.encode("12345"));
            user.setRole("ROLE_USER");

            userRepository.save(user);

            System.out.println("Normal user created successfully!");
        }
    }
}