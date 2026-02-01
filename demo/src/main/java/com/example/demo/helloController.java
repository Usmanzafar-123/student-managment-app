package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class helloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Bonnnot!";
    }

    @GetMapping("/hello123")
    public String hello123() {
        return "Hello, Spring boot 123!";
    }
}
