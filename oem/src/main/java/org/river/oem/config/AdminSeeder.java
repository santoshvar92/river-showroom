package org.river.oem.config;

import lombok.RequiredArgsConstructor;
import org.river.oem.entity.User;
import org.river.oem.enums.ROLE;
import org.river.oem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;

    @Value("${app.admin.name}")
    private String adminName;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Value("${app.admin.phoneno}")
    private String adminPhoneNumber;

    @Override
    public void run(String... args) {
        if (userRepository.existsByRole(ROLE.ADMIN)) {
            return; // admin already exists, do nothing
        }
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        User admin = User.builder()
                .role(ROLE.ADMIN)
                .email(adminEmail)
                .passwordHash(encoder.encode(adminPassword))
                .phoneNumber(adminPhoneNumber)
                .name(adminName)
                .build();

        userRepository.save(admin);
    }

}
