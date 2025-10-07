
-- Insert modules
INSERT INTO modules (title, description)
VALUES
    ('Module 1', 'Module 1 description'),
    ('Module 2', 'Module 2 description');

-- Insert lessons related to module
INSERT INTO lessons (title, description, module_id)
VALUES
    ('Lesson 1', 'Lesson 1 description', 1),
    ('Lesson 2', 'Lesson 2 description', 2);

-- Insert quizzes related to lesson
INSERT INTO quizzes (name, lesson_id)
VALUES
    ('Quiz 1 - Lesson 1', 1),
    ('Quiz 2 - Lesson 2', 2);

-- Insert questions related to quiz
INSERT INTO questions (text, quiz_id)
VALUES
    ('What is 1 + 1?', 1),
    ('What is a group of flamingos called?', 2),
    ('What is the name for the dot above the letters i and j?', 2);

-- Insert answers related to quiz
INSERT INTO answers (text, correct, question_id)
VALUES
    ('0', false, 1),
    ('1', false, 1),
    ('2', true, 1),
    ('3', false, 1),

    ('A parliament', false, 2),
    ('A flock', false, 2),
    ('A gaggle', false, 2),
    ('A flamboyance', true, 2),

    ('A tittle', true, 3),
    ('A dot', false, 3),
    ('A speck', false, 3);
