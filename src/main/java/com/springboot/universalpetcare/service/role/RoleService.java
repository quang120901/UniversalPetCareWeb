package com.springboot.universalpetcare.service.role;

import java.util.Collection;
import java.util.List;

import org.springframework.stereotype.Service;

import com.springboot.universalpetcare.model.Role;
import com.springboot.universalpetcare.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleService implements IRoleService {
    private final RoleRepository roleRepository;

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Role getRoleById(Long id) {
        return roleRepository.findById(id).orElse(null);
    }

    @Override
    public Role getRoleByName(String roleName) {
        return roleRepository.findByName(roleName);
    }

    @Override
    public void saveRole(Role role) {
        roleRepository.save(role);
    }

    @Override
    public Collection<Role> setUserRoles(List<String> roles) {
        return roles.stream().map(roleName ->
                roleRepository.findByName("ROLE_"+roleName)).toList();   
    }
    
}
