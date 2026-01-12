package com.example.auth_service.controller;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.example.auth_service.controller.dto.CreateUser;
import com.example.auth_service.exception.UserAlreadyExistsException;
import com.example.auth_service.models.Role;
import com.example.auth_service.models.User;
import com.example.auth_service.repositories.RoleRepository;
import com.example.auth_service.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RestController
public class UserController {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public UserController(UserRepository userRepository,
                          RoleRepository roleRepository,
                          BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @PostMapping("/user")
    @Transactional
    public ResponseEntity<Void> newUser(@RequestBody CreateUser createUser) {
        var basicRole = roleRepository.findByName(Role.Values.BASIC.name())
                .orElseThrow(() -> new RuntimeException("Role BASIC não encontrada"));
        var userFromDb = userRepository.findByUsername(createUser.username());

        if (userFromDb.isPresent()) {
            throw new UserAlreadyExistsException("User already exists");
        }
        var user = new User();
        user.setUsername(createUser.username());
        user.setPassword(bCryptPasswordEncoder.encode(createUser.password()));
        Set<Role> roles = new HashSet<>();
        roles.add(basicRole);
        user.setRoles(roles);

        userRepository.save(user);

        return ResponseEntity.ok().build();
    }

    @GetMapping("/users")
    @PreAuthorize("hasAuthority('SCOPE_ADMIN')")
    public ResponseEntity<List<User>> listUsers() {
        var users = userRepository.findAll();
        return ResponseEntity.ok(users);
    }
}
