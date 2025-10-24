package com.example.room_management.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller

public class ViewController {

    @GetMapping("/")
    public String homePage(Model model) {
        return "index";
    }
}
