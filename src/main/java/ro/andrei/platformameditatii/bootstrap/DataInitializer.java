package ro.andrei.platformameditatii.bootstrap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ro.andrei.platformameditatii.model.User;
import ro.andrei.platformameditatii.repository.UserRepository;

// executes code during application startup
@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // administrative username from application properties
    @Value("${admin.setup.username}")
    private String adminUsername;

    // administrative password from application properties
    @Value("${admin.setup.password}")
    private String adminPassword;

    // uses constructor injection for better testing and security
    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // checks for existing administrator and saves default record if missing
    @Override
    public void run(String... args) throws Exception {
        User adminExists = userRepository.findByUsername(adminUsername);

        if (adminExists == null) {
            String encodedPassword = passwordEncoder.encode(adminPassword);
            User admin = new User(adminUsername, encodedPassword, "ADMIN", true);
            userRepository.save(admin);
        }
    }
}