package com.sakshitokekar.MotivationalMessage;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
public class AuthController {

    @Autowired
    StatsService stats;

    @GetMapping("/check")
    public String check(Authentication auth) {
        String username = auth.getName();
        String role = auth.getAuthorities().iterator().next().getAuthority();
        return username + "," + role;  // example: admin,ROLE_ADMIN
    }

    // ADMIN ONLY
    @GetMapping("/stats")
    public String stats() {
        return "API Hit Count = " + stats.getCount();
    }
}
