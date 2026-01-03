package com.example.inventory.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {


    @GetMapping("/main")
    public String main() {
        return "main";
    }

    @GetMapping("/change-password")
    public String changePassword() {
        return "change-password";
    }
}
