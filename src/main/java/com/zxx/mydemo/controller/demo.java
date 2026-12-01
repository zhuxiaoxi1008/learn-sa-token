package com.zxx.mydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cn.dev33.satoken.annotation.SaCheckPermission;

@RestController
@RequestMapping ("/demo")
public class Demo {
    
    @GetMapping("/hi")
    @SaCheckPermission("demo:hi")
    public String hi(){
        return "hello world";
    }

    @GetMapping("add")
    @SaCheckPermission("demo:add")
    public String add(){
        return "add success";
    }

}
