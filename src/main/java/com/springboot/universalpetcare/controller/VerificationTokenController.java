package com.springboot.universalpetcare.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

import com.springboot.universalpetcare.repository.UserRepository;
import com.springboot.universalpetcare.service.token.IVerificationTokenService;
import com.springboot.universalpetcare.ultis.UrlMapping;


@RestController
@RequiredArgsConstructor
@RequestMapping(UrlMapping.TOKEN_VERIFICATION)
public class VerificationTokenController {
    private final IVerificationTokenService verificationTokenService;
    private final UserRepository userRepository;
}
