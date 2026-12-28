package com.springboot.universalpetcare.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.universalpetcare.model.Role;

public interface RoleRepository extends JpaRepository<Role, Long>{

    Role findByName(String roleName);
    
}
