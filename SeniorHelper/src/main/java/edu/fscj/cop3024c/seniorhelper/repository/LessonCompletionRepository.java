package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.LessonCompletion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LessonCompletionRepository extends JpaRepository<LessonCompletion, Long> {
    Optional<LessonCompletion> findByUsernameAndLesson(String username, Lesson lesson);
    List<LessonCompletion> findByUsernameAndLesson_Module_Id(String username, Long moduleId);
    void deleteByUsernameAndLesson(String username, Lesson lesson); // optional "undo"
}
