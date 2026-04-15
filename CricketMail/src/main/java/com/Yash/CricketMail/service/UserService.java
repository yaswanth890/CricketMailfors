package com.Yash.CricketMail.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Yash.CricketMail.model.User;
import com.Yash.CricketMail.repo.UserRepository;

import lombok.Data;

@Service
@Data
public class UserService {

	@Autowired
	private UserRepository repo;

	@Autowired
	private EmailService emailService;

	public String register(User user) {
		repo.save(user);
		return "User Registered Successfully";
	}

	public String login(String email, String password) {
	    User user = repo.findByEmail(email)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    System.out.println(user.getEmail());
	    if (user.getPassword().equals(password)) {
	        emailService.sendEmail(user.getEmail());
	        return "Login Successful + Email Sent";
	    } else {
	        return "Invalid Password";
	    }
	}	
}