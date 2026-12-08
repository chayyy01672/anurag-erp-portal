package com.example.controller;

import com.example.model.Course;
import com.example.repository.CourseRepository;
import com.example.repository.UserRepository;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public ApiController(CourseRepository courseRepository,
                         UserRepository userRepository) {
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/courses")
    public List<Course> courses() {
        return courseRepository.findAll();
    }

    @GetMapping("/admin/users")
    public List<?> users() {
        return userRepository.findAll().stream()
                .map(u -> Map.of("username", u.getUsername(),
                                 "role", u.getRole().name()))
                .toList();
    }
}