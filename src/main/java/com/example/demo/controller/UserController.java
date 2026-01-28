package com.example.demo.controller;

import com.example.demo.config.DataSourceConfig;
import com.example.demo.config.TargetDataSource;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/primary")
    @TargetDataSource(DataSourceConfig.PRIMARY)
    public ResponseEntity<List<User>> listPrimary() {
        return ResponseEntity.ok(userService.list());
    }

    @GetMapping("/secondary")
    @TargetDataSource(DataSourceConfig.SECONDARY)
    public ResponseEntity<List<User>> listSecondary() {
        return ResponseEntity.ok(userService.list());
    }

    @PostMapping("/primary")
    @TargetDataSource(DataSourceConfig.PRIMARY)
    public ResponseEntity<User> savePrimary(@RequestBody User user) {
        userService.save(user);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/secondary")
    @TargetDataSource(DataSourceConfig.SECONDARY)
    public ResponseEntity<User> saveSecondary(@RequestBody User user) {
        userService.save(user);
        return ResponseEntity.ok(user);
    }
}
