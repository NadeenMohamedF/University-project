package com.uni.user.config;

import com.uni.user.model.Role;
import com.uni.user.model.StudySystem;
import com.uni.user.model.User;
import com.uni.user.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Demo student so the app can be tried without signing up: student1@uni.edu / Student@123.
 * MAINSTREAM, batch 2025, no major yet (mainstream students choose one at level 3).
 * Idempotent: skipped when the email already exists. Disable with DEMO_SEED=false.
 */
@Component
@Order(2)
@ConditionalOnProperty(name = "demo.seed", havingValue = "true", matchIfMissing = true)
public class UserDemoSeeder implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(UserDemoSeeder.class);

    private final UserRepository users;
    private final PasswordEncoder encoder;

    public UserDemoSeeder(UserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {
        if (users.existsByEmailIgnoreCase("student1@uni.edu")) return;
        User s = new User();
        s.setStudentCode("2025001");
        s.setName("Demo Student");
        s.setEmail("student1@uni.edu");
        s.setPasswordHash(encoder.encode("Student@123"));
        s.setRole(Role.STUDENT);
        s.setStudySystem(StudySystem.MAINSTREAM);
        s.setAdmissionYear(2025);
        users.save(s);
        log.info("Seeded demo student student1@uni.edu");
    }
}
