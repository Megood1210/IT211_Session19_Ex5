package com.bai5.config;

import com.bai5.entity.User;
import com.bai5.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.findByUsername("vinh").isEmpty()) {
            User user = User.builder()
                    .username("vinh")
                    .password(passwordEncoder.encode("123456"))
                    .role("EMPLOYEE")
                    .build();
            userRepository.save(user);
        }
    }
}