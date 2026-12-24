package com.springboot.universalpetcare.service.token;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.springboot.universalpetcare.model.User;
import com.springboot.universalpetcare.model.VerificationToken;
import com.springboot.universalpetcare.repository.UserRepository;
import com.springboot.universalpetcare.repository.VerificationTokenRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VerificationTokenService implements IVerificationTokenService{
    private final UserRepository userRepository;
    private final VerificationTokenRepository verificationTokenRepository;

    @Override
    public String validateToken(String token) {
        Optional<VerificationToken> theToken = findByToken(token);
        if(theToken.isEmpty()) {
            return "INVALID";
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveVerificationTokenForUser'");
    }

    @Override
    public VerificationToken generateNewVerificationToken(String oldToken) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'generateNewVerificationToken'");
    }

    @Override
    public Optional<VerificationToken> findByToken(String token) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByToken'");
    }

    @Override
    public void deleteVerificationToken(Long tokenId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteVerificationToken'");
    }

    @Override
    public boolean isTokenExpired(String token) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isTokenExpired'");
    }
    
}
