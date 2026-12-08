package com.zxx.mydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/demo")
public class Demo {
    
    @GetMapping("/hi")
    public String hi(){
        return "hello world";
    }

    @GetMapping("add")
    public String add(){
        return "add success";
    }

}
