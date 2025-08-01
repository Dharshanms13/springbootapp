package com.example.springbootappec2.samplecontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleControllerEC2 {

    @GetMapping("/api/v1/sample")
    public String sampleEndpoint() {
        return "Hello from SampleControllerEC2!";
    } 
}
