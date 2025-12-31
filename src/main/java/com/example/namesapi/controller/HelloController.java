package com.example.namesapi.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, World!";
    }
    
    @GetMapping("/api/names")
    public List<String> getNames() {
        return Arrays.asList("Alice", "Bob", "Charlie", "Radhika");
    }
}
