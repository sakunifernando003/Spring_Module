package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("char")
public class CharacterMappingController {
    @GetMapping("item/I???")
    public String index() {
        return "Hello World";
    }
    @GetMapping("????/search")
    public String index2() {
        return "Hello World";
    }
}
