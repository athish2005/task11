package com.example.task2.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.example.task2.Entities.User;
import com.example.task2.Repository.UserRepository;

import org.springframework.web.bind.annotation.PostMapping;





@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String view() {
        return "first-form.html";
    }
    

   @GetMapping("/add")
    public String showform(Model model) {
        model.addAttribute("user", new User());
        return "add-user.html";
    }

    @PostMapping("/add")
    public String saveuser(@ModelAttribute User user) {
        userRepository.save(user);
        return "redirect:/display";
    }
    @GetMapping("/display")
    public String viewuser(Model model) {
        model.addAttribute("User", userRepository.findAll());
        return "display-user.html";
    }

   
    
}
