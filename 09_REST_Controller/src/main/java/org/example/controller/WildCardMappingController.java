package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("wild")

public class WildCardMappingController {

    @GetMapping("test/*/hello")
    public String hello() {
        return "Hello World";
    }

    @GetMapping("hello/*/*")
    public String hello1() {
        return "Hello World";
    }

}
