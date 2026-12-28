package com.springboot.universalpetcare.service.role;

import java.util.Collection;
import java.util.List;

import com.springboot.universalpetcare.model.Role;

public interface IRoleService {
    List<Role> getAllRoles();
    Role getRoleById(Long id);
    Role getRoleByName(String roleName);
    void saveRole(Role role);

    Collection<Role> setUserRoles(List<String> roles);
}
