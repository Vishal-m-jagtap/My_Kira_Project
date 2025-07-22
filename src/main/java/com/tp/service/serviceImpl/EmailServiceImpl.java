package com.tp.service.serviceImpl;

import com.tp.model.entities.CartItem;
import com.tp.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

//    @Value("${spring.mail.username}")
//    private String fromEmail;

//    public void sendRegistrationEmail2(String toEmail,String subject,String body){
//        SimpleMailMessage message=new SimpleMailMessage();
//        message.setFrom("kharwarpy@rknec.edu");
//        message.setTo(toEmail);
//        message.setText(body);
//        message.setSubject(subject);
//
//        javaMailSender.send(message);
//        System.out.println("Mail Sent Successfully...");
//    }

    @Override
    public void sendRegistrationEmail(String from, String to, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("noorainrsheikh@gmail.com");
        message.setTo(to);
        message.setSubject("Registration Successful");
        message.setText("Hello " + name + ",\n\n You're registered successfully!");

        javaMailSender.send(message);
    }
    @Override
    public void sendProductDeliveredMail(String to, String name, List<CartItem> cartItems) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();

        mailMessage.setFrom("rushishingate143@gmail.com");
        mailMessage.setTo(to);
        mailMessage.setSubject("Your Products Delivered Successfully!");

        StringBuilder sb = new StringBuilder();
        sb.append("Hi ").append(name).append(",\n\n");
        sb.append("Your order has been delivered successfully! Here are the details:\n\n");

        if ( !cartItems.isEmpty()) {
            int count = 1;
            for (CartItem item : cartItems) {
                sb.append(count++).append(". Product: ").append(item.getProduct().getName())
                        .append("\n   Quantity: ").append(item.getQuantity())
                        .append("\n   Price: ₹").append(String.format("%.2f", item.getProduct().getPrice()))
                        .append("\n\n");
            }
        } else {
            sb.append("No items found in your cart.\n");
        }

        sb.append("Thank you for shopping with us!\n");
        sb.append("The Kira Team");

        mailMessage.setText(sb.toString());
        javaMailSender.send(mailMessage);
    }

    @Override
    public void sendOrderCancelledMail(String to, String name, List<CartItem> cartItems) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom("rushishingate143@gmail.com");
        mailMessage.setTo(to);
        mailMessage.setSubject("Your Order Has Been Cancelled");

        StringBuilder sb = new StringBuilder();
        sb.append("Hi ").append(name).append(",\n\n");
        sb.append("We're sorry to inform you that your order has been cancelled. Here are the items that were in your cart:\n\n");

        if (!cartItems.isEmpty()) {
            int count = 1;
            for (CartItem item : cartItems) {
                sb.append(count++).append(". Product: ").append(item.getProduct().getName())
                        .append("\n   Quantity: ").append(item.getQuantity())
                        .append("\n   Price: ₹").append(String.format("%.2f", item.getProduct().getPrice()))
                        .append("\n\n");
            }
        } else {
            sb.append("No items found in your cart.\n");
        }

        sb.append("If this was a mistake or you have questions, please contact our support team.\n\n");
        sb.append("Thank you for considering us.\n");
        sb.append("The Kira Team");

        mailMessage.setText(sb.toString());
        javaMailSender.send(mailMessage);
    }

}
