package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.LessonCompletion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LessonCompletionRepository extends JpaRepository<LessonCompletion, Long> {
    List<LessonCompletion> findAllByUserId(Integer userId);
    boolean existsByUserIdAndLessonId(Integer userId, Long lessonId);
}
