package com.example.jukebox.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
//http://localhost:8080/api
public class HomeController {
    
    @GetMapping("/hello")
    // http://localhost:8080/hello
    public String helloWorld() {
        return "Ciao Mondo! Benvenuti in Spring Boot!";
    }

}