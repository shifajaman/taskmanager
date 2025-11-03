package com.shifa.taskmanager.service;

import com.shifa.taskmanager.model.Task;
import com.shifa.taskmanager.model.AppUser;
import com.shifa.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
@Service
public class TaskService {
    @Autowired private TaskRepository taskRepo;

    public List<Task> getTasksByUser(AppUser user) {
        return taskRepo.findByUser(user);
    }

    public Task save(Task task) {
        return taskRepo.save(task);
    }

    public void delete(Long id) {
        taskRepo.deleteById(id);
    }
    public Optional<Task> findById(Long id) {
        return taskRepo.findById(id);
    }
}
