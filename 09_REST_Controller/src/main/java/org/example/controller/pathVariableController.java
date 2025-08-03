package org.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("path")
public class pathVariableController {

    //path/12
    @GetMapping(path = "{id}")
    public String hello04(String id) {
        return "Hello World";
    }
    //path/sakuni/71

    @GetMapping(path = "{name}/{age}")
    public String hello05(@PathVariable("name") String name, @PathVariable("age") int age) {
        return "Name : " + name + " Age : " + age;
    }

    //path/customer/I001
    @GetMapping(path = "{id:[I][0-9]{3}}")
    public String hello06(@PathVariable("id")String id) {
        return "hello " + id;
    }

    //path/item/I002/branch/panadura
    @GetMapping(path = "item/{code:[I][0-9]{3}}/branch/{city}")
    public String hello07(@PathVariable("code")String code,@PathVariable("city")String city) {
        return "hello07 :"+code+","+city;
    }


}
