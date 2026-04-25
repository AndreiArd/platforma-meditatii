package ro.andrei.platformameditatii.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ro.andrei.platformameditatii.model.User;
import ro.andrei.platformameditatii.repository.UserRepository;

// handles user accounts and registration
@Controller
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // constructor injection for repository and password encoder
    public UserController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // shows the page to create a new student account
    @GetMapping("/creare-cont")
    public String showRegistrationPage() {
        return "creare-cont";
    }

    // processes registration data and checks security rules
    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            RedirectAttributes redirectAttributes) {

        // checks if the username is too short
        if (username.length() < 5) {
            redirectAttributes.addFlashAttribute("error", "numele de utilizator trebuie sa aiba minim 5 caractere.");
            return "redirect:/creare-cont";
        }

        // checks if the password meets complexity rules
        if (password.length() < 5 || !password.matches(".*[A-Z].*") || !password.matches(".*\\d.*")) {
            redirectAttributes.addFlashAttribute("error", "parola trebuie sa aiba minim 5 caractere, o litera mare si o cifra.");
            return "redirect:/creare-cont";
        }

        // checks if the username is already taken in the database
        User existingUser = userRepository.findByUsername(username);
        if (existingUser != null) {
            redirectAttributes.addFlashAttribute("error", "acest nume de utilizator este deja folosit.");
            return "redirect:/creare-cont";
        }

        // encrypts the password and saves the new student account
        String hashedPassword = passwordEncoder.encode(password);
        User newUser = new User(username, hashedPassword, "STUDENT", false);
        userRepository.save(newUser);

        // sends a success message to the next page
        redirectAttributes.addFlashAttribute("success", "utilizator creat cu succes!");

        return "redirect:/creare-cont";
    }

    // shows the login page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }
}