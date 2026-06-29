package com.codewithsam.store.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcomestore {
    @GetMapping("/welcome")
    public String printWelcome(){
        return "Welcome to this Grocery Store";
    }
}
