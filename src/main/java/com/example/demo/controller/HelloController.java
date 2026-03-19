package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    /**
     * 打招呼
     * @return
     */
    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }
}

