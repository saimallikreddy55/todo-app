package com.todoapp.service;

import com.todoapp.dto.TodoRequest;
import com.todoapp.dto.TodoResponse;
import com.todoapp.entity.Todo;
import com.todoapp.entity.User;
import com.todoapp.exception.ResourceNotFoundException;
import com.todoapp.repository.TodoRepository;
import com.todoapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository todoRepository;
    private final UserRepository userRepository;

    // Helper: get User entity by email (email = JWT subject = our "username")
    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public TodoResponse createTodo(TodoRequest request, String email) {
        User user = getUserByEmail(email);

        Todo todo = new Todo();
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setCompleted(request.getCompleted() != null ? request.getCompleted() : false);
        todo.setPriority(request.getPriority() != null ? request.getPriority() : Todo.Priority.MEDIUM);
        todo.setDueDate(request.getDueDate());
        todo.setUser(user);  // Set ownership!

        // save() returns the saved entity (with id, createdAt, etc. populated)
        return TodoResponse.from(todoRepository.save(todo));
    }

    public List<TodoResponse> getAllTodos(String email) {
        User user = getUserByEmail(email);
        // stream().map() is like PHP array_map() — transforms each element
        return todoRepository.findByUser(user)
                .stream()
                .map(TodoResponse::from)   // Method reference: calls TodoResponse.from(todo)
                .collect(Collectors.toList());
    }

    public TodoResponse getTodoById(Long id, String email) {
        User user = getUserByEmail(email);
        // findByIdAndUser ensures the todo belongs to THIS user (ownership check)
        Todo todo = todoRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found with id: " + id));
        return TodoResponse.from(todo);
    }

    public TodoResponse updateTodo(Long id, TodoRequest request, String email) {
        User user = getUserByEmail(email);
        Todo todo = todoRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found with id: " + id));

        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setCompleted(request.getCompleted());
        todo.setPriority(request.getPriority());
        todo.setDueDate(request.getDueDate());

        return TodoResponse.from(todoRepository.save(todo));
    }

    public void deleteTodo(Long id, String email) {
        User user = getUserByEmail(email);
        Todo todo = todoRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found with id: " + id));
        todoRepository.delete(todo);
    }

    public TodoResponse toggleComplete(Long id, String email) {
        User user = getUserByEmail(email);
        Todo todo = todoRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found with id: " + id));
        todo.setCompleted(!todo.getCompleted());  // Flip the boolean
        return TodoResponse.from(todoRepository.save(todo));
    }
}