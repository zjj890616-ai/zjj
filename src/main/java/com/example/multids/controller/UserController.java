package com.example.multids.controller;

import com.example.multids.entity.User;
import com.example.multids.service.UserQueryService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserQueryService userQueryService;

    public UserController(UserQueryService userQueryService) {
        this.userQueryService = userQueryService;
    }

    @GetMapping("/primary")
    public List<User> listPrimary() {
        return userQueryService.listFromPrimary();
    }

    @GetMapping("/secondary")
    public List<User> listSecondary() {
        return userQueryService.listFromSecondary();
    }
}
