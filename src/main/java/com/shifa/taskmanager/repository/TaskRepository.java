package com.shifa.taskmanager.repository;

import com.shifa.taskmanager.model.Task;
import com.shifa.taskmanager.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByUser(AppUser user);
}