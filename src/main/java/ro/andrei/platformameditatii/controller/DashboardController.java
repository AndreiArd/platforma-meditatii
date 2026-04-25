package ro.andrei.platformameditatii.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ro.andrei.platformameditatii.model.Lesson;
import ro.andrei.platformameditatii.model.User;
import ro.andrei.platformameditatii.repository.LessonRepository;
import ro.andrei.platformameditatii.repository.UserRepository;

// handles administrative tasks in the private dashboard
@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    private final UserRepository userRepository;
    private final LessonRepository lessonRepository;

    // constructor injection for database repositories
    public DashboardController(UserRepository userRepository, LessonRepository lessonRepository) {
        this.userRepository = userRepository;
        this.lessonRepository = lessonRepository;
    }

    // displays the main dashboard for the administrator
    @GetMapping
    public String showDashboard(Model model, Authentication authentication) {
        User currentUser = userRepository.findByUsername(authentication.getName());

        // security check to ensure only admins can enter
        if (!"ADMIN".equals(currentUser.getRole())) {
            return "redirect:/";
        }

        // adds student list and lesson list to the view
        model.addAttribute("elevi", userRepository.findByRole("STUDENT"));
        model.addAttribute("lectii", lessonRepository.findAll());
        return "dashboard";
    }

    // opens the page for creating a new lesson
    @GetMapping("/lectii/creare")
    public String showCreateForm(Model model) {
        model.addAttribute("lectie", new Lesson());
        return "form-lectie";
    }

    // opens the page for editing an existing lesson
    @GetMapping("/lectii/editare/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Lesson lesson = lessonRepository.findById(id).orElseThrow();
        model.addAttribute("lectie", lesson);
        return "form-lectie";
    }

    // saves the lesson data from the form to the database
    @PostMapping("/lectii/salvare")
    public String saveLesson(@ModelAttribute Lesson lesson) {
        lessonRepository.save(lesson);
        return "redirect:/dashboard";
    }

    // switches the approval status for a student account
    @PostMapping("/acces/{id}")
    public String toggleAccess(@PathVariable Long id) {
        User user = userRepository.findById(id).orElse(null);
        if (user != null) {
            user.setApproved(!user.isApproved());
            userRepository.save(user);
        }
        return "redirect:/dashboard";
    }

    // removes a lesson record from the system
    @PostMapping("/lectii/stergere/{id}")
    public String deleteLesson(@PathVariable Long id) {
        lessonRepository.deleteById(id);
        return "redirect:/dashboard";
    }
}