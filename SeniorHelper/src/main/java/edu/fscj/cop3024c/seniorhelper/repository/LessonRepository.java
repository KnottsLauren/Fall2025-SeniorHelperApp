package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
    // lets us count/get lessons by module *without* relying on Module.getLessons()
    List<Lesson> findByModule_Id(Long moduleId);
}
