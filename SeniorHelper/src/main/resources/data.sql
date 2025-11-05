-- =========================
-- Users (seniors, caregiver, admin)
-- =========================
INSERT INTO users (username, salt, hash, role) VALUES
--password for john_senior is: 'secret'
('john_senior', 'LtCVoshAkJOF0kXJ8yGHD+z+hztNoHgOPiyNTYrwtTQ=', '1WBSr9UjobnB3hSZP4dm6BdY/Ty9KVNm87tQzleFleQ=', 'SENIOR'),
--password for marcus_senior is: 'secret'
('marcus_senior', '2XSCnfTcAtmqAz2spFrQ485117zmpm3T0shmb4B1Ekc=', 'erIME0CmHLpgwuqFDNJNlSrGusZOg9VUi3hMheoN5jU=', 'SENIOR'),
--password for mary_caregiver is: 'secret'
('mary_caregiver', 'cv0weiNwvybnHCR3YsUzCRrraJ+YiKQlMehm7zr145g=', 'UDOvjdfjxLfGQ/rLQo64McaqTZC6sWFYVg50eQz9ln4=', 'CAREGIVER'),
--password for tom_admin is 'password123'
('tom_admin', 'ckdLErrxnNXpPiSXcY+anolzjffKq30SM4Uj7/PO920=', 'REmng8SaDTQd3QIBEqf3dsDEo6IJARoQYmbTdm/YmRc=', 'ADMIN');

-- =========================
-- Modules (2)
-- =========================
INSERT INTO modules (title, description)
VALUES
('Module 1', 'Recognizing Common Scam Tactics'),
('Module 2', 'Password Safety and Account Protection');

-- =========================
-- Lessons (2 per module)
-- =========================
INSERT INTO lessons (title, description, module_id)
VALUES
-- Module 1
('Lesson 1', 'What are Email and Text Scams?', 1),
('Lesson 2', 'Spotting Phishing Websites: URLs, padlocks, and warning signs seniors should know.', 1),

-- Module 2
('Lesson 1', 'Creating Strong Passwords', 2),
('Lesson 2', 'Two-Factor Authentication: Why it matters and how to set it up safely.', 2);

-- =========================
-- Quizzes (1 per module)
-- =========================
INSERT INTO quizzes (name, module_id)
VALUES
    ('Quiz - Recognizing Common Scam Tactics', 1),
    ('Quiz - Password Safety and Account Protection', 2);

-- =========================
-- Questions
-- =========================
-- Module 1 Quiz Questions
INSERT INTO questions (text, quiz_id) VALUES
    ('What is one clue that a text message might be fake?', 1),
    ('A friend asks for gift cards urgently by text. What should you do?', 1),
    ('Which behavior helps reduce text scam risk?', 1);

-- Module 2 Quiz Questions
INSERT INTO questions (text, quiz_id) VALUES
    ('Which URL looks the most legitimate for your bank?', 2),
    ('What does the lock icon (HTTPS) actually mean?',     2),
    ('Which of these is a red flag on a shopping site?',   2);

-- =========================
-- Answers
-- =========================

-- Quiz 1, Q1
INSERT INTO answers (text, correct, question_id) VALUES
('A. It uses your first and last name.', FALSE, (SELECT question_id FROM questions WHERE text = 'What is one clue that a text message might be fake?' AND quiz_id = 1)),
('B. It comes from a known number.', FALSE, (SELECT question_id FROM questions WHERE text = 'What is one clue that a text message might be fake?' AND quiz_id = 1)),
('C. It contains spelling mistakes', TRUE, (SELECT question_id FROM questions WHERE text = 'What is one clue that a text message might be fake?' AND quiz_id = 1));

-- Quiz 1, Q2
INSERT INTO answers (text, correct, question_id) VALUES
('A. Buy the cards and send the codes immediately', FALSE, (SELECT question_id FROM questions WHERE text = 'A friend asks for gift cards urgently by text. What should you do?' AND quiz_id = 1)),
('B. Call your friend using a trusted number to verify', TRUE, (SELECT question_id FROM questions WHERE text = 'A friend asks for gift cards urgently by text. What should you do?' AND quiz_id = 1)),
('C. Reply with your bank info to help them faster', FALSE, (SELECT question_id FROM questions WHERE text = 'A friend asks for gift cards urgently by text. What should you do?' AND quiz_id = 1));

-- Quiz 1, Q3
INSERT INTO answers (text, correct, question_id) VALUES
('A. Click links in any message that looks urgent', FALSE, (SELECT question_id FROM questions WHERE text = 'Which behavior helps reduce text scam risk?' AND quiz_id = 1)),
('B. Don’t reply to unknown senders and block/report spam', TRUE, (SELECT question_id FROM questions WHERE text = 'Which behavior helps reduce text scam risk?' AND quiz_id = 1)),
('C. Share your PIN if the message says it’s your bank', FALSE, (SELECT question_id FROM questions WHERE text = 'Which behavior helps reduce text scam risk?' AND quiz_id = 1));

-- Quiz 2, Q1
INSERT INTO answers (text, correct, question_id) VALUES
('A. bank.example.com.security-check.io', FALSE, (SELECT question_id FROM questions WHERE text = 'Which URL looks the most legitimate for your bank?' AND quiz_id = 2)),
('B. secure-bank-login.co', FALSE, (SELECT question_id FROM questions WHERE text = 'Which URL looks the most legitimate for your bank?' AND quiz_id = 2)),
('C. bank.example.com', TRUE, (SELECT question_id FROM questions WHERE text = 'Which URL looks the most legitimate for your bank?' AND quiz_id = 2));

-- Quiz 2, Q2
INSERT INTO answers (text, correct, question_id) VALUES
('A. The site is 100% trustworthy and safe', FALSE, (SELECT question_id FROM questions WHERE text = 'What does the lock icon (HTTPS) actually mean?' AND quiz_id = 2)),
('B. Your connection is encrypted, but you still must verify', TRUE, (SELECT question_id FROM questions WHERE text = 'What does the lock icon (HTTPS) actually mean?' AND quiz_id = 2)),
('C. The site is owned by the government', FALSE, (SELECT question_id FROM questions WHERE text = 'What does the lock icon (HTTPS) actually mean?' AND quiz_id = 2));

-- Quiz 2, Q3
INSERT INTO answers (text, correct, question_id) VALUES
('A. Typosquatted domain and unrealistic discounts', TRUE, (SELECT question_id FROM questions WHERE text = 'Which of these is a red flag on a shopping site?' AND quiz_id = 2)),
('B. Clear return policy and known payment options', FALSE, (SELECT question_id FROM questions WHERE text = 'Which of these is a red flag on a shopping site?' AND quiz_id = 2)),
('C. Contact information that matches official channels', FALSE, (SELECT question_id FROM questions WHERE text = 'Which of these is a red flag on a shopping site?' AND quiz_id = 2));

-- =========================
-- Lesson Completions
-- =========================
INSERT INTO lesson_completions (user_id, lesson_id, completed_at) VALUES
-- John finishes Lesson 1 from Module 1
(1, 1, CURRENT_TIMESTAMP - INTERVAL '5 days'),

-- Marcus skips ahead and completes Lesson 1 from Module 2
(2, 3, CURRENT_TIMESTAMP - INTERVAL '3 days');

-- =========================
-- Quiz Completions
-- =========================
INSERT INTO quiz_completions (user_id, quiz_id, completed_at) VALUES
-- John finishes Quiz 1 from Module 1
(1, 1, CURRENT_TIMESTAMP - INTERVAL '2 days');

-- =========================
-- Appointments
-- =========================
INSERT INTO appointments (senior_id, title, location, notes, date_start, date_end, time_start, time_end)
VALUES
    (1, 'Yearly Physical', 'UF Health North', 'Just a yearly checkup',
     DATE '2025-12-25', DATE '2025-12-25', TIME '13:43:41', TIME '14:43:41');