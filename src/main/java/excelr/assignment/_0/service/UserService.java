package excelr.assignment._0.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import excelr.assignment._0.dto.LoginRequest;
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
	
	public String checkLogin(LoginRequest loginRequest) {
		
			
			
			//user exists with this username existss 
			//checlk password match
			User u=userRepository.findByUserName(loginRequest.getUsername()).orElseThrow(()->new RuntimeException("user does not  exists"));
			
			if(passwordEncoder.matches(loginRequest.getPassword(),u.getUserPassword())) {
				
				
				String tk=jwtService.generateToken(u.getUserName(),u.getRole());
				return tk;
			}
			//generate token and return it 
			
			throw new RuntimeException( "User with this username does not exists");
		
		
	}

	public Optional<User> getUserDetails(String username) {
		
		return userRepository.findByUserName(username);
		
	
		
//		return userRepository.findByUsername(username).orElseThrow(()->throw new RuntimeException("user with this  username not found"));
	}

}
