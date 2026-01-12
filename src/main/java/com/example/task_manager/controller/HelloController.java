package com.example.task_manager.controller;


import com.example.task_manager.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
// тестовый контроллер
@RestController
public class HelloController {

    private final GreetingService greetingService;

    @Autowired
    public HelloController(GreetingService greetingService){
        this.greetingService = greetingService;
    }


    @GetMapping("/hello")
    public String sayHello(){
        return greetingService.generateGreeting();
    }

}
