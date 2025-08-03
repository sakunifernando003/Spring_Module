package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api")

public class ExactMappingController {
    @GetMapping
    public String hello() {
        return "Hello World";
    }

    @GetMapping("hello")
    public String hello2() {
        return "Hello 2";
    }

    @GetMapping("hello/three")
    public String hello3() {
        return "Hello 3";
    }

    @GetMapping("hello/three/four")
    public String hello4() {
        return "Hello 4";
    }


}
