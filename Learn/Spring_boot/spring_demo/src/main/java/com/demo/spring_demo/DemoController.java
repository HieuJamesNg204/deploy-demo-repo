package com.demo.spring_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/greeting")
public class DemoController {
    @GetMapping
    public String greet() {
        return "Hi there! This is a warm greeting from Earth!";
    }
}
