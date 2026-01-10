package com.gabryel.security.playground.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("/public")
    public String test(){
        return "Endpoint público";
    }

    @GetMapping("/user")
    public String user(){
        return "Endpoint USER";
    }

    @GetMapping("/admin")
    public String admin(){
        return "Endpoint ADMIN";
    }
}
