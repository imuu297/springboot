package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello(){
        return "第一个SpringBoot接口成功啦！";
    }
    @GetMapping("/hi")
    public String hi(String name){
        return "你好，" + name;
    }

}
