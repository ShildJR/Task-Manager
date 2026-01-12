package com.example.task_manager.service;

import org.springframework.stereotype.Service;

@Service
public class SimpleGreetingService implements GreetingService{

    @Override
    public String generateGreeting(){
        return "Привет из сервисного слоя";
    }
}
