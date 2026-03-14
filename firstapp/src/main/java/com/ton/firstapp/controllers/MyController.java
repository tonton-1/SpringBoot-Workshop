package com.ton.firstapp.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

    @GetMapping("/")
    public String display(){
        return "Hi Wattancahai";
    }
    @GetMapping("/about")
    public String about(){
        return "เกี่ยวกับเรา";
    }
    @GetMapping("/api")
    public String api(){
        return "Test api path";
    }
}
