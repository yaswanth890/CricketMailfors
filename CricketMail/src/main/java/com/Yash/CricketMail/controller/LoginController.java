package com.Yash.CricketMail.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @GetMapping("/api/login")
    public String login(@RequestParam String email, @RequestParam String password) {

        if(email.equals("test@gmail.com") && password.equals("1234")) {
            return "Login Success";
        } else {
            return "Invalid Credentials";
        }
    }
}
