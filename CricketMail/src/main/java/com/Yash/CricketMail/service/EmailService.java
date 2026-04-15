package com.Yash.CricketMail.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String toEmail) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Cricket Slot Booking");

        message.setText(
            "Hello Player,\n\n" +
            "Your cricket slot has been successfully booked!\n" +
            "Timing: 1 Hour to 2 Hours\n\n" +
            "Enjoy your game! 🏏"
        );

        message.setFrom("yourgmail@gmail.com");

        mailSender.send(message);
    }
}
