package org.example.project.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class GeneralController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from the Alumni Portal API!";
    }

    @GetMapping("/status")
    public String status() {
        return "Alumni Portal API is running smoothly.";
    }

    @PostMapping("/echo")
    public String echo(@RequestBody String message) {
        return "You sent: " + message;
    }
}
