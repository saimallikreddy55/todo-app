-- Create and select database
CREATE DATABASE IF NOT EXISTS todo_app CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE todo_app;

-- ─── Users table ────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS users (
                                     id         BIGINT       NOT NULL AUTO_INCREMENT,
                                     username   VARCHAR(50)  NOT NULL,
    email      VARCHAR(100) NOT NULL,
    password   VARCHAR(255) NOT NULL,   -- BCrypt hash
    created_at DATETIME     DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_users_email (email),
    UNIQUE KEY uk_users_username (username)
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ─── Todos table ────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS todos (
                                     id          BIGINT       NOT NULL AUTO_INCREMENT,
                                     user_id     BIGINT       NOT NULL,
                                     title       VARCHAR(200) NOT NULL,
    description TEXT,
    completed   TINYINT(1)   NOT NULL DEFAULT 0,
    priority    ENUM('LOW','MEDIUM','HIGH') NOT NULL DEFAULT 'MEDIUM',
    due_date    DATE,
    created_at  DATETIME     DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    INDEX idx_todos_user_id (user_id),
    CONSTRAINT fk_todos_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ─── Notes table ────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS notes (
                                     id         BIGINT       NOT NULL AUTO_INCREMENT,
                                     user_id    BIGINT       NOT NULL,
                                     title      VARCHAR(200) NOT NULL,
    body       TEXT,
    created_at DATETIME     DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    INDEX idx_notes_user_id (user_id),
    CONSTRAINT fk_notes_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ─── Sample seed data ───────────────────────────────────────────────
-- Passwords are BCrypt hashes of "password123"
INSERT INTO users (username, email, password) VALUES
                                                  ('alice',   'alice@example.com',   '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
                                                  ('bob',     'bob@example.com',     '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy'),
                                                  ('charlie', 'charlie@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');

INSERT INTO todos (user_id, title, description, completed, priority, due_date) VALUES
                                                                                   (1, 'Set up Spring Boot project',      'Initialize with Spring Initializr',      1, 'HIGH',   '2024-12-01'),
                                                                                   (1, 'Build JWT authentication',        'Implement login and register endpoints',  0, 'HIGH',   '2024-12-05'),
                                                                                   (1, 'Create Angular components',       'Build login, register, todo list pages',  0, 'MEDIUM', '2024-12-10'),
                                                                                   (1, 'Write API documentation',         'Document all REST endpoints',             0, 'LOW',    NULL),
                                                                                   (1, 'Deploy to Railway',               'Set up production deployment',            0, 'MEDIUM', '2024-12-20'),
                                                                                   (2, 'Learn Spring Security',           'Study filter chain and JWT flow',         0, 'HIGH',   '2024-12-08'),
                                                                                   (2, 'Practice JPA relationships',      'OneToMany and ManyToOne examples',        1, 'MEDIUM', '2024-12-03'),
                                                                                   (2, 'Build inventory management app', 'Next project in learning path',           0, 'LOW',    NULL),
                                                                                   (3, 'Read Java Streams tutorial',      'Understand stream().map().collect()',      1, 'MEDIUM', NULL),
                                                                                   (3, 'Set up MySQL locally',            'Install and configure MySQL 8',           1, 'HIGH',   '2024-11-28');

INSERT INTO notes (user_id, title, body) VALUES
                                             (1, 'JWT Token Structure', 'A JWT has 3 parts: header.payload.signature\nEach part is Base64 URL encoded.\nThe payload contains claims like sub (subject = email) and exp (expiration).'),
                                             (1, 'Spring Bean Scopes',  'Singleton (default): one instance per Spring context.\nPrototype: new instance every time.\nRequest/Session: one per HTTP request/session.'),
                                             (2, 'Angular Signals vs BehaviorSubject', 'Signals are Angular 17+ reactive primitives.\nBehaviorSubject is from RxJS.\nBoth hold state and notify subscribers on change.'),
                                             (2, 'MySQL vs PostgreSQL',  'MySQL: faster reads, simpler, wide hosting support.\nPostgreSQL: more features (arrays, JSON), stricter SQL.'),
                                             (3, 'Project ideas',        'Project 1: Todo App (current)\nProject 2: Inventory Management\nProject 3: Blog Platform\nProject 4: E-commerce cart\nProject 5: Real-time chat');