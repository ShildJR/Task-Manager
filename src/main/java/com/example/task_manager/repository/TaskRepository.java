package com.example.task_manager.repository;

import com.example.task_manager.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

// Класс для хранение задач и генерации Id
@Repository
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    // Получаем все задачи
    public List<Task> findAll(){
        return new ArrayList<>(tasks);
    }
    // Получаем задачу по Id
    public Optional<Task> findById(Long id){
        return tasks.stream().filter(task -> task.getId().equals(id)).findFirst();
    }
    // Сохраняет задачу
    public Task save(Task task){
        if (task.getId() == null){
            task.setId(counter.getAndIncrement());
            tasks.add(task);
            return task;
        }else{
            tasks.removeIf(t -> t.getId().equals(task.getId()));
            tasks.add(task);
            return task;
        }
    }

    // Удаляет задачу
    public void deleteById(Long id){
        tasks.removeIf(task -> task.getId().equals(id));
    }
}
