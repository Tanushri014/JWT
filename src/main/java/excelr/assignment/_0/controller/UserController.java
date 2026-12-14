package excelr.assignment._0.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.context.SecurityContextHolder;
import excelr.assignment._0.entity.User;
import excelr.assignment._0.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/user/profile")
	public Optional<User> getCurrentUserDetails() {
		
		
		//get current logged in user from security context 
		String username=SecurityContextHolder.getContext().getAuthentication().getName();
		return userService.getUserDetails(username);
	}

}
