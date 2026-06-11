package com.todoapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity                   // Marks this class as a JPA entity (maps to a DB table)
@Table(name = "users")    // Specifies the exact table name (default would be "user")
@Data                     // Lombok: generates getters, setters, toString, equals, hashCode
@NoArgsConstructor        // Lombok: generates no-arg constructor (required by JPA)
@AllArgsConstructor       // Lombok: generates constructor with all fields
public class User {

    @Id                                                     // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)     // AUTO_INCREMENT
    private Long id;

    @Column(nullable = false, unique = true, length = 50)   // NOT NULL, UNIQUE, VARCHAR(50)
    private String username;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private String password;  // Stored as BCrypt hash, never plain text

    @CreationTimestamp                              // Hibernate sets this on INSERT
    @Column(name = "created_at", updatable = false) // updatable=false prevents accidental updates
    private LocalDateTime createdAt;

    // One user can have many todos. mappedBy="user" means the "user" field in Todo owns the FK.
    // cascade=ALL: when user is deleted, todos are deleted. orphanRemoval: same.
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Todo> todos = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Note> notes = new ArrayList<>();
}