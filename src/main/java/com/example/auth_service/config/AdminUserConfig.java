package com.example.auth_service.config;

import com.example.auth_service.models.Role;
import com.example.auth_service.models.User;
import com.example.auth_service.repositories.RoleRepository;
import com.example.auth_service.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@Configuration
public class AdminUserConfig implements CommandLineRunner {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    @Value("${app.admin.username}")
    private String adminUsername;
    @Value("${app.admin.password}")
    private String adminPassword;

    public AdminUserConfig(RoleRepository roleRepository,
                           UserRepository userRepository,
                           BCryptPasswordEncoder bCryptPasswordEncoder) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.bCryptPasswordEncoder = bCryptPasswordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        Role roleAdmin = roleRepository.findByName(Role.Values.ADMIN.name())
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setName(Role.Values.ADMIN.name());
                    return roleRepository.save(role);
                });

        userRepository.findByUsername(adminUsername).ifPresentOrElse(
                user -> System.out.println("Admin já existe"),
                () -> {
                    User user = new User();
                    user.setUsername(adminUsername);
                    user.setPassword(bCryptPasswordEncoder.encode(adminPassword));

                    Set<Role> roles = new HashSet<>();
                    roles.add(roleAdmin);
                    user.setRoles(roles);

                    userRepository.save(user);
                    System.out.println("Admin criado com role ADMIN");
                }
        );
    }
}
