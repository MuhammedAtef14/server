package com.example.server;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class controller {

    @GetMapping
    public String giveName(){
        return "Atef";
    }

    @GetMapping("/status")
    public String getStatus() {
        return "User system is up and running!";
    }
}
