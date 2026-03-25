package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CSEController {

    @GetMapping("/")
    public String hello() {
        return "Hello from  Deployment!";
    }
}