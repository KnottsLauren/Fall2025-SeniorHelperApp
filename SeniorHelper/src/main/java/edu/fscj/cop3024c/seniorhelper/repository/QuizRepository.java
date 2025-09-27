package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByLessonId(Long lessonId);
    Optional<Quiz> findByQuizAndLessonId(Long quizId, Long lessonId);
}