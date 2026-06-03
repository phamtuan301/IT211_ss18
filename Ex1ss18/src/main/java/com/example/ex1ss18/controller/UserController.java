package com.example.ex1ss18.controller;

import com.example.ex1ss18.dto.UpdateRoleRequest;
import com.example.ex1ss18.entity.User;
import com.example.ex1ss18.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(
            UserService userService
    ) {
        this.userService = userService;
    }

    // GET CURRENT USER
    @GetMapping("/me")
    public User getCurrentUser(
            Authentication authentication
    ) {
        return userService.getCurrentUser(authentication);
    }

    // ADMIN UPDATE ROLE
    @PutMapping("/{id}/role")
    public User updateRole(
            @PathVariable Long id,
            @RequestBody UpdateRoleRequest request
    ) {

        return userService.updateRole(
                id,
                request.getRole()
        );
    }
}


