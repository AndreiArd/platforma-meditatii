package ro.andrei.platformameditatii.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ro.andrei.platformameditatii.model.User;
import ro.andrei.platformameditatii.repository.UserRepository;

// connects the database user records to the spring security system
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    // constructor injection for the user repository component
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // finds a user record and converts it to a security details object
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);

        // stops the process if the requested username does not exist
        if (user == null) {
            throw new UsernameNotFoundException("user not found");
        }

        // maps database fields to the internal security user format
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }
}