package com.example.task_manager.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class SimpleGreetingServiceTest {
    private final SimpleGreetingService service = new SimpleGreetingService();

    @Test
    void generateGreeting_shouldReturnExpectedString(){
        String result = service.generateGreeting();

        assertNotNull(result);
        assertEquals("Привет из сервисного слоя", result);
    }
}
