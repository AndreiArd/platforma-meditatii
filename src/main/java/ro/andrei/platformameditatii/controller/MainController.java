package ro.andrei.platformameditatii.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ro.andrei.platformameditatii.model.User;
import ro.andrei.platformameditatii.repository.UserRepository;

// handles main public pages of the website
@Controller
public class MainController {

    private final UserRepository userRepository;

    // constructor injection for the user repository
    public MainController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // shows the home page and checks if a user is logged in
    @GetMapping("/")
    public String showIndex(Model model, Authentication authentication) {
        // if user is logged in, add user data to the page model
        if (authentication != null && authentication.isAuthenticated()) {
            User user = userRepository.findByUsername(authentication.getName());
            model.addAttribute("user", user);
        }
        return "index";
    }

    // shows the about me page
    @GetMapping("/despre")
    public String showAboutPage() {
        return "despre";
    }

    // shows the contact information page
    @GetMapping("/contact")
    public String showContactPage() {
        return "contact";
    }
}