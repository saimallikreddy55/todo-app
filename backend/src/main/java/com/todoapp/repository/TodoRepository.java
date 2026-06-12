package com.todoapp.repository;

import com.todoapp.entity.Todo;
import com.todoapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    // SELECT * FROM todos WHERE user_id = ?
    List<Todo> findByUser(User user);

    // SELECT * FROM todos WHERE user_id = ? AND completed = ?
    List<Todo> findByUserAndCompleted(User user, Boolean completed);

    // SELECT * FROM todos WHERE id = ? AND user_id = ? (ownership check!)
    Optional<Todo> findByIdAndUser(Long id, User user);
}