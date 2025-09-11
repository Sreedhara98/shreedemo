package com.example.Shree.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/hi")
    public String getHi(){
        return "hello world";
    }
    //version 1
    public String hhd()
    {
        return  "fff";
    }
    //version 2
    public int ref()
    {
        return 77;
    }
}
