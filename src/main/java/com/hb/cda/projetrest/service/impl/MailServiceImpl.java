package com.hb.cda.projetrest.service.impl;

import com.hb.cda.projetrest.model.Participant;
import com.hb.cda.projetrest.service.MailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Service
public class MailServiceImpl implements MailService {

    private JavaMailSender mailSender;

    public MailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendEmailValidation(Participant participant, String token) {

        // URL du backend pour valider le compte
        String serverUrl = ServletUriComponentsBuilder.fromCurrentContextPath().toUriString();
        String activationLink = serverUrl + "/api/account/validate/" + token;

        // URL du frontend pour rediriger vers la page de login après activation
        String frontendLoginUrl = "http://localhost:3000/login"; // à adapter en prod

        String message = """
                <p>To validate your account, click on the following link:</p>
                <p><a href="%s">Activate my account</a></p>
                <br/>
                <p>Once your account is activated, you can login using the link below:</p>
                <p><a href="%s">Go to Login Page</a></p>
                """.formatted(activationLink, frontendLoginUrl);

        sendMAilBase(participant.getEmail(), message, "Spring Holiday Email Validation");
    }

    private void sendMAilBase(String to, String message, String subject){
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);
            helper.setTo(to);
            helper.setFrom("projecrest@human-booster.fr");
            helper.setSubject("ProjetRest Email Validation");

            helper.setText(message,true); //Temporaire, email à remplacer par un JWT
            mailSender.send(mimeMessage);


        } catch (MailException | MessagingException e) {
            throw  new RuntimeException("Unable to send mail", e);
        }
    }
}
