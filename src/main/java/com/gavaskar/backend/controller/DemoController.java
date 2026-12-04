package com.gavaskar.backend.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/demo")
public class DemoController {

    public record WelcomeResponse(String message, String name) {};
//    @GetMapping("/home")
    @RequestMapping(path = "/home",method = RequestMethod.GET)
    public WelcomeResponse sayHello() {

        return new WelcomeResponse("Welcome to API world","Gavaskar");
    }
}
