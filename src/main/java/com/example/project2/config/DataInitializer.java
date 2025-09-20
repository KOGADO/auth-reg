package com.example.project2.config;

import com.example.project2.model.Role;
import com.example.project2.model.User;
import com.example.project2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // Создаем администратора по умолчанию, если его нет
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@edumanager.com");
            admin.setPassword(passwordEncoder.encode("Admin123!"));
            admin.setFirstName("Администратор");
            admin.setLastName("Системы");
            admin.setRole(Role.ADMIN);
            admin.setEnabled(true);
            
            try {
                userRepository.save(admin);
                System.out.println("Создан администратор по умолчанию: admin / Admin123!");
            } catch (Exception e) {
                System.err.println("Ошибка создания администратора: " + e.getMessage());
            }
        }
        
        // Создаем тестового пользователя
        if (!userRepository.existsByUsername("user")) {
            User user = new User();
            user.setUsername("user");
            user.setEmail("user@edumanager.com");
            user.setPassword(passwordEncoder.encode("User123!"));
            user.setFirstName("Тестовый");
            user.setLastName("Пользователь");
            user.setRole(Role.USER);
            user.setEnabled(true);
            
            try {
                userRepository.save(user);
                System.out.println("Создан тестовый пользователь: user / User123!");
            } catch (Exception e) {
                System.err.println("Ошибка создания пользователя: " + e.getMessage());
            }
        }
        
        // Создаем модератора
        if (!userRepository.existsByUsername("moderator")) {
            User moderator = new User();
            moderator.setUsername("moderator");
            moderator.setEmail("moderator@edumanager.com");
            moderator.setPassword(passwordEncoder.encode("Moderator123!"));
            moderator.setFirstName("Модератор");
            moderator.setLastName("Системы");
            moderator.setRole(Role.MODERATOR);
            moderator.setEnabled(true);
            
            try {
                userRepository.save(moderator);
                System.out.println("Создан модератор: moderator / Moderator123!");
            } catch (Exception e) {
                System.err.println("Ошибка создания модератора: " + e.getMessage());
            }
        }
    }
}
