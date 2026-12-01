package com.zxx.mydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class demo {
    
    @GetMapping("/hi")
    public String hi(){
        return "hello world";
    }

}
