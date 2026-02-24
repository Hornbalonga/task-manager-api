package com.pedro.taskmanager.service;

import com.pedro.taskmanager.model.Task;
import com.pedro.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task criar(Task task) {
        return taskRepository.save(task);
    }

    public List<Task> listarTodas() {
        return taskRepository.findAll();
    }

    public Optional<Task> buscarPorId(Long id) {
        return taskRepository.findById(id);
    }

    public void deletar(Long id) {
        taskRepository.deleteById(id);
    }

}
