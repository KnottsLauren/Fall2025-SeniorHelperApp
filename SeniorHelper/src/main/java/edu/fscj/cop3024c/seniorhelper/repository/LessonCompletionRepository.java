package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.LessonCompletion;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LessonCompletionRepository extends JpaRepository<LessonCompletion, Long> {
    List<LessonCompletion> findAllByUser(User user);
    boolean existsByUserAndLesson(User user, Lesson lesson);
}
