package com.springboot.universalpetcare.data;

import com.springboot.universalpetcare.repository.RoleRepository;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.springboot.universalpetcare.model.Admin;
import com.springboot.universalpetcare.model.Patient;
import com.springboot.universalpetcare.model.Role;
import com.springboot.universalpetcare.model.Veterinarian;
import com.springboot.universalpetcare.repository.AdminRepository;
import com.springboot.universalpetcare.repository.PatientRepository;
import com.springboot.universalpetcare.repository.UserRepository;
import com.springboot.universalpetcare.repository.VeterinarianRepository;
import com.springboot.universalpetcare.service.role.RoleService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DefaultDataInitializer implements ApplicationListener<ApplicationReadyEvent> {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final VeterinarianRepository veterinarianRepository;
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;
    private final AdminRepository adminRepository;
    private final RoleService roleService;

    DefaultDataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        Set<String> defaultRoles = Set.of("ROLE_ADMIN", "ROLE_PATIENT", "ROLE_VET");
        createDefaultRoleIfNotExits(defaultRoles);

        createDefaultAdminIfNotExists();
        createDefaultVetIfNotExits();
        createDefaultPatientIfNotExits();
    }


    private void createDefaultVetIfNotExits() {
        Role vetRole = roleService.getRoleByName("ROLE_VET");
        for(int i = 1; i<=10; i++) {
            String defaultEmail = "vet"+i+"@gmail.com";
            if(userRepository.existsByEmail(defaultEmail)) {
                continue;
            }
            Veterinarian vet = new Veterinarian();
            vet.setFirstName("Vet");
            vet.setLastName("Number" + i);
            vet.setGender("Not Specified");
            vet.setPhoneNumber("1234567890");
            vet.setEmail(defaultEmail);
            vet.setPassword(passwordEncoder.encode("password"+i));
            vet.setUserType("VET");
            vet.setSpecialization("Dermatologist");
            Veterinarian theVet = veterinarianRepository.save(vet);
            theVet.setEnabled(true);
            System.out.println("Default vet user " + i + " created successfully.");
        }
    }

    private void createDefaultPatientIfNotExits() {
        Role patientRole = roleService.getRoleByName("ROLE_PATIENT");
        for(int i = 1; i<=10; i++) {
            String defaultEmail = "pat"+i+"@gmail.com";
            if(userRepository.existsByEmail(defaultEmail)) {
                continue;
            }
            Patient pat = new Patient();
            pat.setFirstName("Pat");
            pat.setLastName("Patient" + i);
            pat.setGender("Not Specified");
            pat.setPhoneNumber("1234567890");
            pat.setEmail(defaultEmail);
            pat.setPassword(passwordEncoder.encode("password"+i));
            pat.setRoles(new HashSet<>(Collections.singletonList(patientRole)));
            Patient  thePatient = patientRepository.save(pat);
            thePatient.setEnabled(true);
            System.out.println("Default vet user " + i + " created successfully.");
        }
    }

    private void createDefaultAdminIfNotExists() {
        Role adminRole = roleService.getRoleByName("ROLE_ADMIN");
        final String defaultAdminEmail = "admin@email.com";
        if(userRepository.findByEmail(defaultAdminEmail).isPresent()) {
            return;
        }

        Admin admin = new Admin();
        admin.setFirstName("UPC");
        admin.setLastName("Admin");
        admin.setGender("Female");
        admin.setPhoneNumber("222222222");
        admin.setEmail(defaultAdminEmail);
        admin.setPassword(passwordEncoder.encode("00220033"));
        admin.setUserType("ADMIN");
        admin.setRoles(new HashSet<>(Collections.singletonList(adminRole)));

        Admin theAdmin = adminRepository.save(admin);
        theAdmin.setEnabled(true);
        System.out.println("Default admin user created successfully");

    }

    private void createDefaultRoleIfNotExits(Set<String> roles) {
        roles.stream()
                .filter(role -> roleRepository.findByName(role).isEmpty())
                .map(Role :: new).forEach(roleRepository::save);
    }
}
