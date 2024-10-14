package com.example.four_wheels.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/fourwheels")
public class HomeController {
    @GetMapping
    public String helloWorld() {
        return "index";
    }
}