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

        User u = new User();

        u.setUsername("tanushri");

        u.setPassword(passwordEncoder.encode("12345"));

        userRepository.save(u);

        System.out.println("Temporary user inserted successfully!");
    }
}