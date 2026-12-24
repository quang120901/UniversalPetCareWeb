package com.springboot.universalpetcare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.universalpetcare.model.VerificationToken;

public interface  VerificationTokenRepository extends JpaRepository<VerificationToken, Long>{
    
}
