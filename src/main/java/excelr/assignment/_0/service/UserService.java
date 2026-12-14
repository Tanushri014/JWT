package excelr.assignment._0.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import excelr.assignment._0.dto.LoginRequest;
import excelr.assignment._0.dto.TokenResponse;
import excelr.assignment._0.entity.User;
import excelr.assignment._0.repository.UserRepository;

@Service
public class UserService {

	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
    private PasswordEncoder passwordEncoder;
	
	public TokenResponse checkLogin(LoginRequest loginRequest) {

	    User u = userRepository.findByUserName(loginRequest.getUsername())
	            .orElseThrow(() ->
	                    new RuntimeException("User does not exist"));

	    if (passwordEncoder.matches(
	            loginRequest.getPassword(),
	            u.getUserPassword())) {

	        String accessToken = jwtService.generateToken(
	                u.getUserName(),
	                u.getRole()
	        );

	        String refreshToken = jwtService.generateRefreshToken(
	                u.getUserName()
	        );

	        return new TokenResponse(accessToken, refreshToken);
	    }

	    throw new RuntimeException("Invalid username or password");
	}

	public Optional<User> getUserDetails(String username) {
		
		return userRepository.findByUserName(username);
		
	
		
//		return userRepository.findByUsername(username).orElseThrow(()->throw new RuntimeException("user with this  username not found"));
	}

}
