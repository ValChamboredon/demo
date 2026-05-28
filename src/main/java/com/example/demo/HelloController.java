package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "oeoeoe";
    }

    @GetMapping("/ci")
    public String sayCI() {
        return "pipeline ci en place!!!!!!!!";
    }
}