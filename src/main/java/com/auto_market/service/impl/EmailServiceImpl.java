package com.auto_market.service.impl; // <-- Tu paquete actual

import com.auto_market.service.EmailService; // <-- ¡Esta es la línea mágica que faltaba!
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // Traemos el correo que configuraste en application.properties
    @Value("${spring.mail.username}")
    private String remitente;

    @Override
    public void enviarCorreo(String destinatario, String asunto, String mensaje) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();

        mailMessage.setFrom(remitente);
        mailMessage.setTo(destinatario);
        mailMessage.setSubject(asunto);
        mailMessage.setText(mensaje);

        // ¡Aquí ocurre la magia! El servidor despacha el email
        mailSender.send(mailMessage);
    }
}