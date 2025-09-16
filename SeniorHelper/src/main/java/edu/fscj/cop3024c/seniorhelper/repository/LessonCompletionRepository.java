package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.LessonCompletion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LessonCompletionRepository extends JpaRepository<LessonCompletion, Long> {
    Optional<LessonCompletion> findByUserIdAndLesson(String userId, Lesson lesson);
    List<LessonCompletion> findByUserIdAndLesson_Module_Id(String userId, Long moduleId);
    void deleteByUserIdAndLesson(String userId, Lesson lesson);
}
