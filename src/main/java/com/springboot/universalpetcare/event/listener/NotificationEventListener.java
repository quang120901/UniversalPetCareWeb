package com.springboot.universalpetcare.event.listener;

import com.springboot.universalpetcare.service.token.VerificationTokenService;

import jakarta.mail.MessagingException;

import java.io.UnsupportedEncodingException;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import com.springboot.universalpetcare.email.EmailService;
import com.springboot.universalpetcare.event.RegistrationCompleteEvent;
import com.springboot.universalpetcare.model.User;
import com.springboot.universalpetcare.service.token.IVerificationTokenService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class NotificationEventListener implements ApplicationListener<ApplicationEvent> {
    private final EmailService emailService;
    private final IVerificationTokenService tokenService;

    @Value("${frontend.base.url}")
    private String frontendBaseUrl;

    @Override
    public void onApplicationEvent(ApplicationEvent event) {
        Object source = event.getSource();
    }


    /*============== Start user registration email verification ==============*/
    private void handleSendRegistrationVerificationEmail(RegistrationCompleteEvent event) {
        User user = event.getUser();
        // Generate a token for the user
        String vToken = UUID.randomUUID().toString();
        // Save the token for the user
        tokenService.saveVerificationTokenForUser(vToken, user);
        // Build the verification url
        String verificationUrl = frontendBaseUrl +"/email-verification?token="+vToken;
        try {
            sendRegistrationVerificationEmail(user, verificationUrl);
        } catch (MessagingException | UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }

    }
}
