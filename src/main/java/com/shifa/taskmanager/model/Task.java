package com.shifa.taskmanager.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Task{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private boolean completed = false;

    // ... inside Task.java
    @ManyToOne
    @JoinColumn(name = "user_id")
    private AppUser user;   // ← change from User to AppUser
}

