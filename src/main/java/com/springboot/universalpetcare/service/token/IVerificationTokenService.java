package com.springboot.universalpetcare.service.token;

import java.util.Optional;

import com.springboot.universalpetcare.model.User;
import com.springboot.universalpetcare.model.VerificationToken;

public interface IVerificationTokenService {
    String validateToken(String token);
    void saveVerificationTokenForUser(String token, User user);
    VerificationToken generateNewVerificationToken(String oldToken);
    Optional<VerificationToken> findByToken(String token);
    void deleteVerificationToken(Long tokenId);
    boolean isTokenExpired(String token);
}
