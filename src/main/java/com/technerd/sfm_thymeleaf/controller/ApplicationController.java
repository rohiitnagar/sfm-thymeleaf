package com.technerd.sfm_thymeleaf.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.technerd.sfm_thymeleaf.entity.Application;
import com.technerd.sfm_thymeleaf.repo.ApplicationRepository;

@Controller
public class ApplicationController {

    @Autowired
    private ApplicationRepository repo;

    // GET page
    @GetMapping("/apply")
    public String showForm() {
        return "apply-form";
    }
    
    @GetMapping("/thank-you")
    public String thankYouPage() {
        return "thank-you";
    }

    // POST submit
    @PostMapping("/apply")
    public String saveApplication(
            @RequestParam String fullName,
            @RequestParam String phone,
            @RequestParam String city,
            @RequestParam String serviceType,
            @RequestParam(required = false) String message
    ) {
    	System.out.println("DATA RECEIVED: " + fullName + " " + phone);
        Application app = new Application();
        app.setFullName(fullName);
        app.setPhone(phone);
        app.setCity(city);
        app.setServiceType(serviceType);
        app.setMessage(message);

        repo.save(app);

        return "redirect:/thank-you";
    }
}