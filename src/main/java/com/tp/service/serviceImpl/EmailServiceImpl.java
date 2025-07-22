package com.tp.service.serviceImpl;

import com.tp.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

   @Override
    public void sendRegistrationEmail(String from, String to, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("noorainrsheikh@gmail.com");
        message.setTo(to);
        message.setSubject("Registration Successful");
        message.setText("Hello " + name + ",\n\n You're registered successfully!");

        javaMailSender.send(message);
    }
}
