package com.example.controller;

import com.example.repository.CourseRepository;
import com.example.repository.UserRepository;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/faculty")
public class FacultyController {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public FacultyController(UserRepository userRepository,
                             CourseRepository courseRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Principal principal, Model model) {
        model.addAttribute("user",
                userRepository.findByUsername(principal.getName()).orElseThrow());
        model.addAttribute("courses", courseRepository.findAll());
        return "faculty/dashboard";
    }
}