package com.example.task.service;

import com.example.task.model.Task;
import com.example.task.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    public TaskService (TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public Task createTask(Task task) {
        task.setStatus(Task.Status.PENDING);
        return taskRepository.save(task);
    }
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }
    public Task markAsDone(Long id) {
        Task task = getTaskById(id);
        task.setStatus(Task.Status.DONE);
        return taskRepository.save(task);
    }
    public Task deleteTaskById(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
        return task;
    }
}
