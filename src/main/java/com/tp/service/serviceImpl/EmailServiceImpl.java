package com.tp.service.serviceImpl;

import com.tp.model.entities.*;
import com.tp.repository.UserRepository;
import com.tp.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {
    private final JavaMailSender javaMailSender;
    private final UserRepository userRepository;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendRegistrationEmail(String from, String to, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);
        message.setSubject("Registration Successful");
        message.setText(
                "Dear " + name + ",\n\n" +
                        "Welcome to KIRA!\n\n" +
                        "We're excited to have you on board. Your registration was successful, and you're now part of a growing community that values innovation and convenience.\n\n" +
                        "Feel free to explore our platform and enjoy a seamless experience with KIRA.\n\n" +
                        "If you have any questions or need assistance, our team is always here to help.\n\n" +
                        "Warm Regards,\n" +
                        "The KIRA Team"
        );


//        javaMailSender.send(message);
    }

    @Override
    public void notifyUsersAboutNewProduct(Product product) {
        List<User> users = userRepository.findAll();

        for (User user : users) {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(user.getEmail());
            message.setSubject("🛒 New Product Added: " + product.getName());

            message.setText(
                    "Dear " + user.getName() + ",\n\n" +
                            "Exciting news from KIRA!\n\n" +
                            "We've just added a brand new product to our collection:\n\n" +
                            "Product: " + product.getName() + "\n" +
                            "Brand: " + product.getBrand() + "\n" +
                            "Category: " + product.getCategory().getName() + "\n\n" +
                            "Be among the first to check it out on our platform!\n\n" +
                            "Thank you for being a valued member of the KIRA community.\n\n" +
                            "Warm Regards,\n" +
                            "The KIRA Team"
            );

            javaMailSender.send(message);
        }
    }

    @Override
    public void sendOrderPlacedMail(String to, String name, Order order, List<OrderItem> orderItems, Address address) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom("rushishingate143@gmail.com");
        mailMessage.setTo(to);
        mailMessage.setSubject("Your Order Has Been Placed Successfully!");

        StringBuilder sb = new StringBuilder();
        sb.append("Hi ").append(name).append(",\n\n");
        sb.append("Your order has been placed successfully! Here are your order details:\n\n");

        if (!orderItems.isEmpty()) {
            int count = 1;
            for (OrderItem item : orderItems) {
                sb.append(count++).append(". Product: ").append(item.getProduct().getName())
                        .append("\n   Quantity: ").append(item.getQuantity())
                        .append("\n   Price: ₹").append(String.format("%.2f", item.getProduct().getPrice()))
                        .append("\n\n");
            }
        } else {
            sb.append("No items found in your order.\n\n");
        }


        sb.append("Delivery Address:\n");
        sb.append(address.getName()).append(",\n");
        sb.append(address.getFlatNumber() != null ? address.getFlatNumber() + ", " : "");
        sb.append(address.getBuilding() != null ? address.getBuilding() + ", " : "");
        sb.append(address.getArea() != null ? address.getArea() + ", " : "");
        sb.append("\n").append(address.getCity() != null ? address.getCity() + ", " : "");
        sb.append(address.getState() != null ? address.getState() : "");
        sb.append("\nPinCode: ").append(address.getPinCode() != null ? address.getPinCode() : "");
        if (address.getLandmark() != null && !address.getLandmark().isBlank()) {
            sb.append("\nLandmark: ").append(address.getLandmark());
        }
        sb.append("\nMobile: ").append(address.getMobileNumber() != null ? address.getMobileNumber() : "").append("\n\n");
        sb.append("Order Amount: ₹").append(String.format("%.2f", order.getTotalAmount())).append("\n");

        sb.append("\nThank you for shopping with us!\nThe Kira Team");

        mailMessage.setText(sb.toString());
        javaMailSender.send(mailMessage);
    }


    @Override
    public void sendOrderDeliveredMail(String to, String name, List<OrderItem> orderItemList) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();

        mailMessage.setFrom("rushishingate143@gmail.com");
        mailMessage.setTo(to);
        mailMessage.setSubject("Your Products Delivered Successfully!");

        StringBuilder sb = new StringBuilder();
        sb.append("Hi ").append(name).append(",\n\n");
        sb.append("Your order has been delivered successfully! Here are the details:\n\n");

        if ( !orderItemList.isEmpty()) {
            int count = 1;
            for (OrderItem item : orderItemList) {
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
    public void sendOrderCancelledMail(String to, String name, List<OrderItem> orderItemList) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom("rushishingate143@gmail.com");
        mailMessage.setTo(to);
        mailMessage.setSubject("Your Order Has Been Cancelled");

        StringBuilder sb = new StringBuilder();
        sb.append("Hi ").append(name).append(",\n\n");
        sb.append("We're sorry to inform you that your order has been cancelled. Here are the items that were in your cart:\n\n");

        if (!orderItemList.isEmpty()) {
            int count = 1;
            for (OrderItem item : orderItemList) {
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
