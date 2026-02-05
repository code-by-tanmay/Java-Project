package com.toc.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.toc.Repository.UserRepository;
import com.toc.entities.User;

@RestController
@RequestMapping("/user")
public class User_Security_Controller {

    private final PasswordEncoder passwordencoder;
	
	@Autowired
	private UserRepository repo;
	@Autowired
	private AuthenticationManager authmanager;

    User_Security_Controller(PasswordEncoder passwordencoder) {
        this.passwordencoder = passwordencoder;
    }
	
	@PostMapping("/register")
	public User register(@RequestBody User user) {
		user.setPassword(passwordencoder.encode(user.getPassword()));
		user.getRole();
		return repo.save(user);
	}
	
	@GetMapping("/login")
	public String login(@RequestBody User user) {
		Authentication auth=	authmanager.authenticate
		(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
		
		if(auth.isAuthenticated()) {
			return "login successfully for user :"+user.getUsername();
		}
		else {
			throw new RuntimeException("invalid credintial");
		}
		
	}

}
