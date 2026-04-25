package ro.andrei.platformameditatii.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import ro.andrei.platformameditatii.model.Lesson;
import ro.andrei.platformameditatii.model.User;
import ro.andrei.platformameditatii.repository.LessonRepository;
import ro.andrei.platformameditatii.repository.UserRepository;

import java.util.List;

// handles lesson viewing for registered students
@Controller
public class LessonController {

    private final LessonRepository lessonRepository;
    private final UserRepository userRepository;

    // constructor injection for better code structure
    public LessonController(LessonRepository lessonRepository, UserRepository userRepository) {
        this.lessonRepository = lessonRepository;
        this.userRepository = userRepository;
    }

    // shows the full list of lessons to approved students
    @GetMapping("/lectii")
    public String listLessons(Model model, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName());

        // blocks access if the student is not yet approved by admin
        if ("STUDENT".equals(user.getRole()) && !user.isApproved()) {
            return "redirect:/";
        }

        List<Lesson> lessons = lessonRepository.findAll();
        model.addAttribute("lectii", lessons);
        model.addAttribute("user", user);
        return "lectii";
    }

    // shows a specific lesson content based on id
    @GetMapping("/lectii/{id}")
    public String viewLesson(@PathVariable Long id, Model model, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName());

        // secondary check for student approval status
        if ("STUDENT".equals(user.getRole()) && !user.isApproved()) {
            return "redirect:/";
        }

        Lesson lesson = lessonRepository.findById(id).orElseThrow();
        model.addAttribute("lectie", lesson);
        model.addAttribute("user", user);
        return "lectie-detalii";
    }
}