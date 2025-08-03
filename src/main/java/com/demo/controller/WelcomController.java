package com.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomController {
    @GetMapping("/message")
    public String getWelcome(){
        return "Welcome to demo app version 2";
    }
}
