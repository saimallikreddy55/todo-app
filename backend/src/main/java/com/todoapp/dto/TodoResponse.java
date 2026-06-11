package com.todoapp.dto;

import com.todoapp.entity.Todo;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class TodoResponse {
    private Long id;
    private String title;
    private String description;
    private Boolean completed;
    private Todo.Priority priority;
    private LocalDate dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Static factory method: converts a Todo entity to a TodoResponse DTO
    // This keeps the mapping logic in one place
    public static TodoResponse from(Todo todo) {
        TodoResponse r = new TodoResponse();
        r.setId(todo.getId());
        r.setTitle(todo.getTitle());
        r.setDescription(todo.getDescription());
        r.setCompleted(todo.getCompleted());
        r.setPriority(todo.getPriority());
        r.setDueDate(todo.getDueDate());
        r.setCreatedAt(todo.getCreatedAt());
        r.setUpdatedAt(todo.getUpdatedAt());
        return r;
    }
}