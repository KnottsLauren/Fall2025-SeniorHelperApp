
-- Insert modules
INSERT INTO modules (title, description)
VALUES
    ('Module 1', 'Recognizing Common Scam Tactics'),
    ('Module 2', 'Password Safety and Account Protection');

-- Insert lessons related to module
INSERT INTO lessons (title, description, module_id)
VALUES
    ('Lesson 1', 'What are Email and Text Scams?', 1),
    ('Lesson 2', 'Creating Strong Passwords', 2);

-- Insert quizzes related to lesson
INSERT INTO quizzes (name, lesson_id)
VALUES
    ('Quiz 1 - Recognizing Common Email and Text Scams', 1),
    ('Quiz 2 - Weak vs. Strong Passwords', 2);

-- Insert questions related to quiz
INSERT INTO questions (text, quiz_id)
VALUES
    ('What is one clue that a text message might be fake?', 1),
    ('What should a strong password include?', 2),
    ('Which of these is the strongest password?', 2);

-- Insert answers related to quiz
INSERT INTO answers (text, correct, question_id)
VALUES
    ('A. It uses your first and last name.', false, 1),
    ('B. It comes from a known number.', false, 1),
    ('C. It contains spelling mistakes', true, 1),

    ('A. Your favorite color.', false, 2),
    ('B. The name of your pet.', false, 2),
    ('C. "password", "abc", or "123"', false, 2),
    ('D. A mix of letters, numbers, and symbols.', true, 2),

    ('A. p@ssword!*2025', true, 3),
    ('B. abc123', false, 3),
    ('C. rememberMyPassword', false, 3);
