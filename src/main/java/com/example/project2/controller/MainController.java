package com.example.project2.controller;

import com.example.project2.model.User;
import com.example.project2.service.StudentService;
import com.example.project2.service.GroupService;
import com.example.project2.service.CourseService;
import com.example.project2.service.AddressService;
import com.example.project2.service.TeacherService;
import com.example.project2.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private GroupService groupService;
    
    @Autowired
    private CourseService courseService;
    
    @Autowired
    private AddressService addressService;
    
    @Autowired
    private TeacherService teacherService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("studentCount", studentService.count());
        model.addAttribute("groupCount", groupService.count());
        model.addAttribute("courseCount", courseService.count());
        model.addAttribute("addressCount", addressService.count());
        model.addAttribute("teacherCount", teacherService.count());
        
        // Добавляем информацию о текущем пользователе
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated() && !authentication.getName().equals("anonymousUser")) {
            User currentUser = userService.findByUsername(authentication.getName()).orElse(null);
            model.addAttribute("currentUser", currentUser);
            
            // Добавляем ролевую информацию
            if (currentUser != null) {
                model.addAttribute("userRole", currentUser.getRole().name());
                model.addAttribute("isAdmin", currentUser.getRole().name().equals("ADMIN"));
                model.addAttribute("isModerator", currentUser.getRole().name().equals("MODERATOR"));
                model.addAttribute("isUser", currentUser.getRole().name().equals("USER"));
            }
        }
        
        return "index";
    }
}
