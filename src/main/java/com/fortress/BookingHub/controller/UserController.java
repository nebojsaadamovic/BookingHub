package com.fortress.BookingHub.controller;


import com.fortress.BookingHub.entity.MyUserDetails;
import com.fortress.BookingHub.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @GetMapping("/profile")
    public String profile() {
        return "Ovo je zaštićen profil endpoint!";
    }


    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminEndpoint() {
        return "Samo admin može videti ovu poruku!";
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/me")
    public ResponseEntity<User> getCurrentUser(
            @AuthenticationPrincipal MyUserDetails userDetails
    ) {

        if (userDetails == null) {
            return ResponseEntity.status(401).build();
        }

        User user = userDetails.getUser();
        return ResponseEntity.ok(user);
    }
}