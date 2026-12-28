package com.springboot.universalpetcare.service.password;

import java.util.Optional;

import com.springboot.universalpetcare.model.User;

public interface IPasswordResetService {
    Optional<User> findUserByPasswordResetToken(String token);
    void passwordResetRequest(String email);
    String newPassword(String password, User user);
}
