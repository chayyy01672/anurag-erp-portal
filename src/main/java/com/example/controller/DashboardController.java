package com.example.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Authentication authentication) {
        for (GrantedAuthority authority : authentication.getAuthorities()) {
            switch (authority.getAuthority()) {
                case "ROLE_ADMIN": return "redirect:/admin/dashboard";
                case "ROLE_FACULTY": return "redirect:/faculty/dashboard";
                case "ROLE_STUDENT": return "redirect:/student/dashboard";
            }
        }
        return "redirect:/login?error=true";
    }
}