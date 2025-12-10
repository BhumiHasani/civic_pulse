package com.civicpulse.util;

import com.civicpulse.model.Role;
import com.civicpulse.model.User;
import com.civicpulse.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository users;
    private final PasswordEncoder enc;

    public DataLoader(UserRepository users, PasswordEncoder enc) {
        this.users = users;
        this.enc = enc;
    }

    @Override
    public void run(String... args) {

        // Create ADMIN if not exists
        if (users.findByEmail("admin@civicpulse.com").isEmpty()) {
            User admin = new User();
            admin.setName("Admin");
            admin.setEmail("admin@civicpulse.com");
            admin.setPasswordHash(enc.encode("admin123"));
            admin.setRole(Role.ADMIN);
            users.save(admin);
        }

        // Create OFFICER if not exists
        if (users.findByEmail("officer@civicpulse.com").isEmpty()) {
            User officer = new User();
            officer.setName("Officer");
            officer.setEmail("officer@civicpulse.com");
            officer.setPasswordHash(enc.encode("officer123"));
            officer.setRole(Role.OFFICER);
            users.save(officer);
        }
    }
}
