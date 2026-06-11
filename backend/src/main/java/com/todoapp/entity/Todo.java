package com.todoapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "todos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")  // Maps to TEXT column instead of VARCHAR
    private String description;

    @Column(nullable = false)
    private Boolean completed = false;

    // @Enumerated(STRING) stores the enum name as text ("LOW", "MEDIUM", "HIGH")
    // Without this, Hibernate would store the ordinal (0, 1, 2) — fragile!
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority = Priority.MEDIUM;

    @Column(name = "due_date")
    private LocalDate dueDate;  // DATE column (no time component)

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp   // Hibernate updates this automatically on every save
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Many todos belong to one user. @ManyToOne is the "owning side" — the FK is here.
    // FetchType.LAZY: don't load the User object until you explicitly access it (performance)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)  // user_id FK column in todos table
    private User user;

    // Inner enum: Priority values for todos
    public enum Priority {
        LOW, MEDIUM, HIGH
    }
}