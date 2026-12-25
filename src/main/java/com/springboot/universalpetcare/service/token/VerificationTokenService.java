package com.springboot.universalpetcare.service.token;

import java.util.Calendar;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.springboot.universalpetcare.model.User;
import com.springboot.universalpetcare.model.VerificationToken;
import com.springboot.universalpetcare.repository.UserRepository;
import com.springboot.universalpetcare.repository.VerificationTokenRepository;
import com.springboot.universalpetcare.ultis.FeedBackMessage;
import com.springboot.universalpetcare.ultis.SystemUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VerificationTokenService implements IVerificationTokenService{
    private final UserRepository userRepository;
    private final VerificationTokenRepository tokenRepository;

    @Override
    public String validateToken(String token) {
        Optional<VerificationToken> theToken = findByToken(token);
        if(theToken.isEmpty()) {
            return FeedBackMessage.INVALID_TOKEN;
        }
        User user = theToken.get().getUser();
        if(user.isEnabled()) {
            return "VERIFIED";
        }
        if(isTokenExpired(token)) {
            return "EXPIRED";
        }
        user.setEnabled(true);
        userRepository.save(user);
        return "VALID";
    }

    @Override
    public void saveVerificationTokenForUser(String token, User user) {
        var verificationToken = new VerificationToken(token, user);
        tokenRepository.save(verificationToken);
    }

    @Override
    public VerificationToken generateNewVerificationToken(String oldToken) {
        Optional<VerificationToken> theToken = findByToken(oldToken);
        if(theToken.isPresent()) {
            var verificationToken = theToken.get();
            verificationToken.setToken(UUID.randomUUID().toString());
            verificationToken.setExpirationDate(SystemUtils.getExpirationTime());
            tokenRepository.save(verificationToken);
        }
        throw new IllegalArgumentException("Invalid verification token " + oldToken);
    }

    @Override
    public Optional<VerificationToken> findByToken(String token) {
        return tokenRepository.findByToken(token);
    }

    @Override
    public void deleteVerificationToken(Long tokenId) {
        tokenRepository.deleteById(tokenId);
    }

    @Override
    public boolean isTokenExpired(String token) {
        Optional<VerificationToken> theToken = findByToken(token);
        if (theToken.isEmpty()) {
            return true;
        }
        VerificationToken verificationToken = theToken.get();
        return verificationToken.getExpirationDate().getTime() <= Calendar.getInstance().getTime().getTime();
    }

}
