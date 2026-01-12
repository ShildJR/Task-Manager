package com.example.task_manager.repository;

import com.example.task_manager.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class TaskRepositoryTest {

    private TaskRepository repository;


    @BeforeEach
    void setUp(){
        repository = new TaskRepository();
    }

    @Test
    void save_shouldAssignId_whenNewTask(){
        Task task = new Task();
        task.setTitle("Test test Task");
        task.setDescription("Test Description");

        Task savedTask = repository.save(task);


        assertNotNull(savedTask.getId());
        assertEquals("Test test Task", savedTask.getTitle());
    }

    @Test
    void findById_shouldReturnTask_whenTaskExists(){
        Task task = new Task();
        task.setTitle("Test Task");
        Task savedTask = repository.save(task);
        Long taskId = savedTask.getId();


        Optional<Task> foundTask = repository.findById(taskId);

        assertTrue(foundTask.isPresent());
        assertEquals(taskId, foundTask.get().getId());
    }


    @Test
    void findAll_shouldReturnAllTasks(){
        repository.save(new Task(null,"Task 1", "Desc 1", false));
        repository.save(new Task(null,"Task 2", "Desc 2", true));

        List<Task> tasks = repository.findAll();
        assertEquals(2, tasks.size());
    }

    @Test
    void deletedById_shouldRemoveTask(){
        Task task = new Task();
        task.setTitle("To delete");
        Task savedTask = repository.save(task);
        Long taskId = savedTask.getId();

        repository.deleteById(taskId);

        assertTrue(repository.findById(taskId).isEmpty());
    }
}
