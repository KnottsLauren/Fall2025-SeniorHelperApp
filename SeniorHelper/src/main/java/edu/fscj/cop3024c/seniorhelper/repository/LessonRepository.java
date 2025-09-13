package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

//@Repository
//public interface LessonRepository extends JpaRepository<Lesson, Long> {
//    // lets us count/get lessons by module *without* relying on Module.getLessons()
//    List<Lesson> findByModuleId(Long moduleId);
////    Lesson findByModuleAndLessonId(Long moduleId, Long lessonId);
////    void deleteByModuleAndLessonId(Long moduleId, Long lessonId);
//}

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {

    List<Lesson> findByModuleId(Long moduleId);

    // Load a lesson only if it belongs to moduleId
    java.util.Optional<Lesson> findByIdAndModuleId(Long lessonId, Long moduleId);

    long deleteByIdAndModuleId(Long lessonId, Long moduleId);

    // Optional helpers
    boolean existsByIdAndModuleId(Long lessonId, Long moduleId);
    long countByModuleId(Long moduleId);
}