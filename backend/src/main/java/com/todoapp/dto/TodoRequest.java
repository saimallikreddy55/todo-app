package com.todoapp.dto;

import com.todoapp.entity.Todo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TodoRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    private String title;

    private String description;   // Optional

    private Boolean completed = false;

    private Todo.Priority priority = Todo.Priority.MEDIUM;

    private LocalDate dueDate;    // Optional: ISO date string "2024-12-31"
}
