-- =====================================================
-- LearnForge — MySQL Database Schema
-- Run: mysql -u root -p < schema.sql
-- =====================================================

CREATE DATABASE IF NOT EXISTS learnforge CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE learnforge;

-- USERS
CREATE TABLE IF NOT EXISTS users (
    id           BIGINT PRIMARY KEY AUTO_INCREMENT,
    name         VARCHAR(120)  NOT NULL,
    email        VARCHAR(255)  NOT NULL UNIQUE,
    password     VARCHAR(255),                        -- NULL for Google OAuth users
    role         ENUM('STUDENT','ADMIN') DEFAULT 'STUDENT',
    provider     ENUM('email','google')  DEFAULT 'email',
    google_id    VARCHAR(255),
    picture_url  VARCHAR(500),
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- COURSES
CREATE TABLE IF NOT EXISTS courses (
    id           BIGINT PRIMARY KEY AUTO_INCREMENT,
    title        VARCHAR(255)  NOT NULL,
    description  TEXT,
    full_desc    TEXT,
    category     VARCHAR(80),
    difficulty   ENUM('Beginner','Intermediate','Advanced') DEFAULT 'Beginner',
    instructor   VARCHAR(120),
    duration     VARCHAR(50),
    icon         VARCHAR(10),
    rating       DECIMAL(3,1)  DEFAULT 4.5,
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- LESSONS
CREATE TABLE IF NOT EXISTS lessons (
    id           VARCHAR(20)   PRIMARY KEY,
    course_id    BIGINT        NOT NULL,
    title        VARCHAR(255)  NOT NULL,
    duration     VARCHAR(30),
    youtube_id   VARCHAR(20),                        -- YouTube video ID for embedded player
    sort_order   INT           DEFAULT 0,
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);

-- ENROLLMENTS
CREATE TABLE IF NOT EXISTS enrollments (
    id           BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id      BIGINT NOT NULL,
    course_id    BIGINT NOT NULL,
    enrolled_at  TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uq_enrollment (user_id, course_id),
    FOREIGN KEY (user_id)   REFERENCES users(id),
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);

-- PROGRESS
CREATE TABLE IF NOT EXISTS progress (
    id           BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id      BIGINT       NOT NULL,
    course_id    BIGINT       NOT NULL,
    lesson_id    VARCHAR(20)  NOT NULL,
    completed    BOOLEAN      DEFAULT FALSE,
    updated_at   TIMESTAMP    DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uq_progress (user_id, lesson_id),
    FOREIGN KEY (user_id)   REFERENCES users(id),
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE,
    FOREIGN KEY (lesson_id) REFERENCES lessons(id) ON DELETE CASCADE
);

-- BOOKMARKS
CREATE TABLE IF NOT EXISTS bookmarks (
    id        BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id   BIGINT NOT NULL,
    course_id BIGINT NOT NULL,
    UNIQUE KEY uq_bookmark (user_id, course_id),
    FOREIGN KEY (user_id)   REFERENCES users(id),
    FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);

-- INDEXES
CREATE INDEX idx_lessons_course   ON lessons(course_id);
CREATE INDEX idx_enroll_user      ON enrollments(user_id);
CREATE INDEX idx_progress_user    ON progress(user_id, course_id);
CREATE INDEX idx_bookmark_user    ON bookmarks(user_id);

-- SAMPLE ADMIN USER (password: admin123 — BCrypt hashed)
INSERT INTO users (name, email, password, role) VALUES
('Admin User', 'admin@learnforge.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN');
