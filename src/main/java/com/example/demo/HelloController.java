package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("hello")
    public String meow(){
        return "<h1>Hello-hello</h1>";
    }

    @GetMapping("bye")
    public String bye(){
        return "<h1>Bye,Bye</h1>";
    }
}
