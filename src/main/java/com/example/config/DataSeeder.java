package com.example.config;

import com.example.model.Course;
import com.example.model.Role;
import com.example.model.User;
import com.example.repository.CourseRepository;
import com.example.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository, CourseRepository courseRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.save(new User("admin", passwordEncoder.encode("admin123"), "Dr. Anita Rao (Dean Academics)", Role.ADMIN));
            userRepository.save(new User("registrar", passwordEncoder.encode("reg123"), "Prof. Suresh Varma (Controller of Exams)", Role.ADMIN));
            userRepository.save(new User("faculty1", passwordEncoder.encode("faculty123"), "Prof. Ravi Kumar (CSE — Full Stack)", Role.FACULTY));
            userRepository.save(new User("faculty2", passwordEncoder.encode("faculty123"), "Dr. Meena Nair (ECE — Embedded & VLSI)", Role.FACULTY));
            userRepository.save(new User("faculty3", passwordEncoder.encode("faculty123"), "Prof. Karthik Sharma (AI & Data Science)", Role.FACULTY));
            userRepository.save(new User("student1", passwordEncoder.encode("student123"), "Sneha Reddy (25EG105A12 • CSE)", Role.STUDENT));
            userRepository.save(new User("25eg504f63", passwordEncoder.encode("chaithanya123"), "Chaithanya (25EG504F63 • ECE)", Role.STUDENT));
            userRepository.save(new User("25eg105b08", passwordEncoder.encode("arjun123"), "Arjun Varma (25EG105B08 • CSE)", Role.STUDENT));
            userRepository.save(new User("25eg104c19", passwordEncoder.encode("priya123"), "Priya Darshini (25EG104C19 • ECE)", Role.STUDENT));
            userRepository.save(new User("25eg106d44", passwordEncoder.encode("rohan123"), "Rohan Kulkarni (25EG106D44 • IT)", Role.STUDENT));
        }

        if (courseRepository.count() == 0) {
            courseRepository.save(new Course("CS301", "Full Stack Web Development (Spring Boot)", "Computer Science"));
            courseRepository.save(new Course("CS302", "Database Management Systems", "Computer Science"));
            courseRepository.save(new Course("EC301", "Digital Electronics & Microcontrollers", "Electronics & Comm."));
            courseRepository.save(new Course("EC304", "Embedded Systems & IoT Lab", "Electronics & Comm."));
            courseRepository.save(new Course("AI305", "Machine Learning Foundations", "AI & Data Science"));
            courseRepository.save(new Course("HS301", "Professional Ethics & Campus Placement Prep", "Humanities & Training"));
        }
    }
}
