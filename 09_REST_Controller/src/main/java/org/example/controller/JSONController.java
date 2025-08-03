package org.example.controller;

import org.example.dto.UserDTO;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.awt.*;

@RestController
@RequestMapping("json")

public class JSONController {
    @PostMapping(value = "save",consumes = MediaType.APPLICATION_JSON_VALUE)
    public String saveUser(@RequestBody UserDTO UserDTO) {
        System.out.println(UserDTO);
        return "saveUser";
    }

    @GetMapping("get")
    public UserDTO getUser() {
        UserDTO userDTO = new UserDTO();
        userDTO.setuId("U001");
        userDTO.getuName("saku");
        userDTO.getuAddress("panadura");


        return userDTO;
    }

}
