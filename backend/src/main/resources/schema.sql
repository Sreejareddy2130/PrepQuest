-- PrepQuest Database Schema
-- MySQL 8.0 compatible initialization script

-- Drop all existing tables first
SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS user_question_progress;
DROP TABLE IF EXISTS user_answer;
DROP TABLE IF EXISTS user_progress;
DROP TABLE IF EXISTS task;
DROP TABLE IF EXISTS coding_question;
DROP TABLE IF EXISTS aptitude_question;  
DROP TABLE IF EXISTS question;
DROP TABLE IF EXISTS leaderboard;
DROP TABLE IF EXISTS users;
SET FOREIGN_KEY_CHECKS = 1;

-- Create Users table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    role VARCHAR(50) NOT NULL DEFAULT 'USER',
    aptitude_score INT DEFAULT 0,
    coding_score INT DEFAULT 0,
    total_score INT DEFAULT 0,
    `rank` INT DEFAULT 0,
    streak INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create Questions table
CREATE TABLE IF NOT EXISTS question (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    type VARCHAR(50) NOT NULL,
    correct_answer TEXT,
    explanation TEXT,
    difficulty INT DEFAULT 1,
    created_by_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (created_by_id) REFERENCES users(id) ON DELETE SET NULL
);

-- Create AptitudeQuestion table
CREATE TABLE IF NOT EXISTS aptitude_question (
    id BIGINT PRIMARY KEY,
    option_a VARCHAR(255),
    option_b VARCHAR(255),
    option_c VARCHAR(255),
    option_d VARCHAR(255),
    FOREIGN KEY (id) REFERENCES question(id) ON DELETE CASCADE
);

-- Create CodingQuestion table
CREATE TABLE IF NOT EXISTS coding_question (
    id BIGINT PRIMARY KEY,
    language VARCHAR(100),
    boilerplate_code TEXT,
    test_cases TEXT,
    FOREIGN KEY (id) REFERENCES question(id) ON DELETE CASCADE
);

-- Create Leaderboard table
CREATE TABLE IF NOT EXISTS leaderboard (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT UNIQUE NOT NULL,
    total_score INT DEFAULT 0,
    aptitude_score INT DEFAULT 0,
    coding_score INT DEFAULT 0,
    `rank` INT DEFAULT 999,
    streak INT DEFAULT 0,
    questions_attempted INT DEFAULT 0,
    questions_solved INT DEFAULT 0,
    accuracy DOUBLE DEFAULT 0.0,
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create Tasks table
CREATE TABLE IF NOT EXISTS task (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    priority VARCHAR(50),
    status VARCHAR(50) DEFAULT 'PENDING',
    created_by_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (created_by_id) REFERENCES users(id) ON DELETE SET NULL
);

-- Create UserProgress table
CREATE TABLE IF NOT EXISTS user_progress (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    total_questions_answered INT DEFAULT 0,
    correct_answers INT DEFAULT 0,
    progress_percentage DECIMAL(5, 2) DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY (user_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create UserAnswer table
CREATE TABLE IF NOT EXISTS user_answer (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    answer_text TEXT,
    is_correct BOOLEAN DEFAULT FALSE,
    score INT DEFAULT 0,
    time_taken INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (question_id) REFERENCES question(id) ON DELETE CASCADE
);

-- Create UserQuestionProgress table
CREATE TABLE IF NOT EXISTS user_question_progress (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    attempt_count INT DEFAULT 0,
    best_score INT DEFAULT 0,
    last_attempted TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY (user_id, question_id),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (question_id) REFERENCES question(id) ON DELETE CASCADE
);

-- Create indexes for better query performance
CREATE INDEX idx_question_type ON question(type);
CREATE INDEX idx_question_difficulty ON question(difficulty);
CREATE INDEX idx_user_answer_user ON user_answer(user_id);
CREATE INDEX idx_user_answer_question ON user_answer(question_id);
CREATE INDEX idx_user_progress_user ON user_progress(user_id);
CREATE INDEX idx_leaderboard_rank ON leaderboard(`rank`);
