package excelr.assignment._0.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.access.prepost.PreAuthorize;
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
	@GetMapping("/admin")
	@PreAuthorize("hasAuthority('ROLE_ADMIN')")
	public String adminAccess() {
	    return "Welcome Admin! You have admin access.";
	}
	
	@GetMapping("/user")
	@PreAuthorize("hasAuthority('ROLE_USER')")
	public String userAccess() {
	    return "Welcome User! You have user access.";
	}

	@GetMapping("/welcome")
	@PreAuthorize("hasAnyAuthority('ROLE_ADMIN','ROLE_USER')")
	public String welcome() {
	    return "Welcome! You are authenticated.";
	}
}
