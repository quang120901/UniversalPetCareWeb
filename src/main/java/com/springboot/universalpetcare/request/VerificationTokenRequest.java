package com.springboot.universalpetcare.request;

import java.util.Date;

import com.springboot.universalpetcare.model.User;

import lombok.Data;

@Data
public class VerificationTokenRequest {
    private String token;
    private Date expirationTime;
    private User user;
}
