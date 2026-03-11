package com.example.CLOUD_DEVOPS.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class controller {
    // 1. Simple GET endpoint
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Spring Boot API";
    }

    // 2. GET endpoint with path variable
    @GetMapping("/greet/{name}")
    public String greetUser(@PathVariable String name) {
        return "Hello " + name + ", welcome to the API!";
    }

    // 3. GET endpoint with query parameter
    @GetMapping("/add")
    public int addNumbers(@RequestParam int a, @RequestParam int b) {
        return a + b;
    }

    // 4. POST endpoint
    @PostMapping("/message")
    public String postMessage(@RequestBody String message) {
        return "Server received: " + message;
    }

}
