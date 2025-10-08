-- =========================
-- Users (seniors, caregiver, admin)
-- =========================
INSERT INTO users (user_id, username, password, role) VALUES
      (1, 'john_senior',   'password123', 'SENIOR'),
      (2, 'alice_senior',  'password123', 'SENIOR'),
      (3, 'mary_caregiver','password123', 'CAREGIVER'),
      (4, 'admin_tom',     'adminpass',   'ADMIN');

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
-- Quizzes (1 per lesson)
-- =========================
INSERT INTO quizzes (name, lesson_id)
VALUES
    ('Quiz 1 - Recognizing Common Email and Text Scams', 1),
    ('Quiz 2 - Spotting Phishing Websites',              2),
    ('Quiz 3 - Creating Strong Passwords',               3),
    ('Quiz 4 - Two-Factor Authentication',               4);

-- =========================
-- Questions
-- =========================

-- Quiz 1 (Lesson 1): Email & Text Scams
INSERT INTO questions (text, quiz_id) VALUES
      ('What is one clue that a text message might be fake?', 1),
      ('A friend asks for gift cards urgently by text. What should you do?', 1),
      ('Which behavior helps reduce text scam risk?', 1);

-- Quiz 2 (Lesson 2): Phishing Websites
INSERT INTO questions (text, quiz_id) VALUES
      ('Which URL looks the most legitimate for your bank?', 2),
      ('What does the lock icon (HTTPS) actually mean?',     2),
      ('Which of these is a red flag on a shopping site?',   2);

-- Quiz 3 (Lesson 1 / Module 2): Strong Passwords
INSERT INTO questions (text, quiz_id) VALUES
      ('What should a strong password include?', 3),
      ('Which of these is the strongest password?', 3),
      ('What is a good strategy for passwords you can remember?', 3);

-- Quiz 4 (Lesson 2 / Module 2): MFA
INSERT INTO questions (text, quiz_id) VALUES
      ('What is the main benefit of MFA?', 4),
      ('Which MFA method is generally more secure?', 4),
      ('You get an unexpected MFA prompt—what should you do?', 4);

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

-- Quiz 3, Q1
INSERT INTO answers (text, correct, question_id) VALUES
     ('A. Your favorite color.', FALSE, (SELECT question_id FROM questions WHERE text = 'What should a strong password include?' AND quiz_id = 3)),
     ('B. The name of your pet.', FALSE, (SELECT question_id FROM questions WHERE text = 'What should a strong password include?' AND quiz_id = 3)),
     ('C. "password", "abc", or "123"', FALSE, (SELECT question_id FROM questions WHERE text = 'What should a strong password include?' AND quiz_id = 3)),
     ('D. A mix of letters, numbers, and symbols.', TRUE, (SELECT question_id FROM questions WHERE text = 'What should a strong password include?' AND quiz_id = 3));

-- Quiz 3, Q2
INSERT INTO answers (text, correct, question_id) VALUES
     ('A. p@ssword!*2025', TRUE, (SELECT question_id FROM questions WHERE text = 'Which of these is the strongest password?' AND quiz_id = 3)),
     ('B. abc123', FALSE, (SELECT question_id FROM questions WHERE text = 'Which of these is the strongest password?' AND quiz_id = 3)),
     ('C. rememberMyPassword', FALSE, (SELECT question_id FROM questions WHERE text = 'Which of these is the strongest password?' AND quiz_id = 3));

-- Quiz 3, Q3
INSERT INTO answers (text, correct, question_id) VALUES
     ('A. Use a long passphrase you can recall', TRUE, (SELECT question_id FROM questions WHERE text = 'What is a good strategy for passwords you can remember?' AND quiz_id = 3)),
     ('B. Keep it short but complex', FALSE, (SELECT question_id FROM questions WHERE text = 'What is a good strategy for passwords you can remember?' AND quiz_id = 3)),
     ('C. Use the same password with a number', FALSE, (SELECT question_id FROM questions WHERE text = 'What is a good strategy for passwords you can remember?' AND quiz_id = 3));

-- Quiz 4, Q1
INSERT INTO answers (text, correct, question_id) VALUES
     ('A. Extra verification an attacker likely lacks', TRUE, (SELECT question_id FROM questions WHERE text = 'What is the main benefit of MFA?' AND quiz_id = 4)),
     ('B. No need for passwords anymore', FALSE, (SELECT question_id FROM questions WHERE text = 'What is the main benefit of MFA?' AND quiz_id = 4)),
     ('C. It speeds up logins', FALSE, (SELECT question_id FROM questions WHERE text = 'What is the main benefit of MFA?' AND quiz_id = 4));

-- Quiz 4, Q2
INSERT INTO answers (text, correct, question_id) VALUES
     ('A. Authenticator app or hardware key', TRUE, (SELECT question_id FROM questions WHERE text = 'Which MFA method is generally more secure?' AND quiz_id = 4)),
     ('B. Email code', FALSE, (SELECT question_id FROM questions WHERE text = 'Which MFA method is generally more secure?' AND quiz_id = 4)),
     ('C. SMS/text code', FALSE, (SELECT question_id FROM questions WHERE text = 'Which MFA method is generally more secure?' AND quiz_id = 4));

-- Quiz 4, Q3
INSERT INTO answers (text, correct, question_id) VALUES
     ('A. Deny it and change your password', TRUE, (SELECT question_id FROM questions WHERE text = 'You get an unexpected MFA prompt—what should you do?' AND quiz_id = 4)),
     ('B. Approve it to make it go away', FALSE, (SELECT question_id FROM questions WHERE text = 'You get an unexpected MFA prompt—what should you do?' AND quiz_id = 4)),
     ('C. Ignore and do nothing', FALSE, (SELECT question_id FROM questions WHERE text = 'You get an unexpected MFA prompt—what should you do?' AND quiz_id = 4));

-- =========================
-- Lesson Completions
-- =========================
INSERT INTO lesson_completions (user_id, lesson_id, completed_at)
VALUES
    -- John finishes both Module 1 lessons
    (1, 1, CURRENT_TIMESTAMP - INTERVAL '5 days'),
    (1, 2, CURRENT_TIMESTAMP - INTERVAL '4 days'),

    -- John starts Module 2 Lesson 1
    (1, 3, CURRENT_TIMESTAMP - INTERVAL '1 day'),

    -- Alice completes Module 1 Lesson 1 and Module 2 Lesson 1
    (2, 1, CURRENT_TIMESTAMP - INTERVAL '3 days'),
    (2, 3, CURRENT_TIMESTAMP - INTERVAL '2 days');
