package com.todoapp.controller;

import com.todoapp.dto.TodoRequest;
import com.todoapp.dto.TodoResponse;
import com.todoapp.service.TodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    // GET /api/todos — get all todos for current user
    // @AuthenticationPrincipal injects the UserDetails object set by JwtAuthFilter
    // userDetails.getUsername() returns the user's email (that's what we stored as subject)
    @GetMapping
    public ResponseEntity<List<TodoResponse>> getAll(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(todoService.getAllTodos(userDetails.getUsername()));
    }

    // POST /api/todos — create new todo
    @PostMapping
    public ResponseEntity<TodoResponse> create(
            @Valid @RequestBody TodoRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(todoService.createTodo(request, userDetails.getUsername()));
    }

    // GET /api/todos/{id}
    // @PathVariable extracts {id} from the URL
    @GetMapping("/{id}")
    public ResponseEntity<TodoResponse> getById(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(todoService.getTodoById(id, userDetails.getUsername()));
    }

    // PUT /api/todos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<TodoResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody TodoRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(todoService.updateTodo(id, request, userDetails.getUsername()));
    }

    // DELETE /api/todos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        todoService.deleteTodo(id, userDetails.getUsername());
        return ResponseEntity.noContent().build();  // 204 No Content
    }

    // PATCH /api/todos/{id}/toggle
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<TodoResponse> toggle(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(todoService.toggleComplete(id, userDetails.getUsername()));
    }
}