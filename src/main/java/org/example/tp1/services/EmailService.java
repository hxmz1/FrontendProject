package org.example.tp1.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOrderConfirmation(String to, double total) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Confirmation de commande");

        message.setText(
                "Votre commande a été confirmée.\n\n" +
                        "Montant total: " + total + " DT\n\n" +
                        "Merci pour votre achat !"
        );

        mailSender.send(message);
    }
}