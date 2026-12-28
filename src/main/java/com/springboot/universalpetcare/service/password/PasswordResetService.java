package com.springboot.universalpetcare.service.password;

import java.util.Optional;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.springboot.universalpetcare.event.PasswordResetEvent;
import com.springboot.universalpetcare.exception.ResourceNotFoundException;
import com.springboot.universalpetcare.model.User;
import com.springboot.universalpetcare.model.VerificationToken;
import com.springboot.universalpetcare.repository.UserRepository;
import com.springboot.universalpetcare.repository.VerificationTokenRepository;
import com.springboot.universalpetcare.service.token.VerificationTokenService;
import com.springboot.universalpetcare.ultis.FeedBackMessage;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PasswordResetService implements IPasswordResetService{
    private final VerificationTokenRepository tokenRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ApplicationEventPublisher eventPublisher;
    private final VerificationTokenService verificationTokenService;

    @Override
    public Optional<User> findUserByPasswordResetToken(String token) {
        return tokenRepository.findByToken(token).map(VerificationToken::getUser);
    }

    @Override
    public void passwordResetRequest(String email) {
        userRepository.findByEmail(email).ifPresentOrElse(user -> {
            PasswordResetEvent passwordResetEvent = new PasswordResetEvent(this, user);
            eventPublisher.publishEvent(passwordResetEvent);
        }, () -> {throw new ResourceNotFoundException(FeedBackMessage.USER_FOUND);});
    }

    @Override
    public String newPassword(String password, User user) {
        try {
            user.setPassword(passwordEncoder.encode(password));
            return "Your password has been reset!";
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }
    
}
