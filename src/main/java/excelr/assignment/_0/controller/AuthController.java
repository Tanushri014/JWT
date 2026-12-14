package excelr.assignment._0.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import excelr.assignment._0.dto.AuthResponse;
import excelr.assignment._0.dto.LoginRequest;
import excelr.assignment._0.dto.TokenResponse;
import excelr.assignment._0.service.UserService;

@RestController
public class AuthController {
	
	@Autowired 
	private UserService userService;
	@PostMapping("/login")
	public TokenResponse login(@RequestBody LoginRequest loginRequest) {
		return userService.checkLogin(loginRequest);
		
		 
	}

}
