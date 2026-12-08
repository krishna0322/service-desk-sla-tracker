package com.devlabs.servicedesk.config;

import com.devlabs.servicedesk.entity.Role;

import com.devlabs.servicedesk.entity.UserAccount;

import com.devlabs.servicedesk.repository.UserAccountRepository;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.boot.CommandLineRunner;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Component;

@Component

public class DataInitializer implements CommandLineRunner {

    private final UserAccountRepository userAccountRepository;

    private final PasswordEncoder passwordEncoder;

    @Value("${app.seed.password}")

    private String seedPassword;

    public DataInitializer(

            UserAccountRepository userAccountRepository,

            PasswordEncoder passwordEncoder) {

        this.userAccountRepository = userAccountRepository;

        this.passwordEncoder = passwordEncoder;

    }

    @Override

    public void run(String... args) {

        createUser("maya", "Maya", Role.EMPLOYEE);

        createUser("sam", "Sam", Role.EMPLOYEE);

        createUser("ravi", "Ravi", Role.AGENT);

        createUser("neha", "Neha", Role.AGENT);

        createUser("lead", "Manager", Role.MANAGER);

        System.out.println("Demo users initialized successfully!");

    }

    private void createUser(

            String username,
            String displayName,
            Role role) {

        UserAccount user = userAccountRepository
                .findByUsername(username)
                .orElse(new UserAccount());

        user.setUsername(username);
        user.setDisplayName(displayName);
        user.setPasswordHash(passwordEncoder.encode(seedPassword));
        user.setRole(role);
        user.setEnabled(true);

        userAccountRepository.save(user);

        System.out.println(username + " created/updated successfully!");
    }
}

 