package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.service.LessonService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modules/{moduleId}/lessons")
public class LessonController {

    @Autowired
    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    // Lesson Endpoints
    // 1. Retrieve existing lessons by module.
    @GetMapping
    public List<Lesson> getLessonsByModuleId(@PathVariable Long moduleId) {
        return lessonService.findLessonsByModuleId(moduleId);
    }
    // 2. Retrieve an existing lesson.
    @GetMapping("/{lessonId}")
    public ResponseEntity<Lesson> getLessonById(@PathVariable Long lessonId) {
        Lesson foundLesson = lessonService.findById(lessonId);
        if (foundLesson != null) {  // 200, Success Response
            return ResponseEntity.status(200).body(foundLesson);
        } else {    // 404, Not Found
            return ResponseEntity.notFound().build();
        }
    }
    // 3. Create a new lesson.
    @PostMapping
    public ResponseEntity<Lesson> createLesson(@PathVariable Long moduleId,
                                               @RequestBody Lesson lesson) {
        Lesson createdLesson = lessonService.create(moduleId, lesson);
        return ResponseEntity.status(201).body(createdLesson);
    }
    // 4. Update an existing lesson by its ID.
    @PutMapping("/{lessonId}")
    public ResponseEntity<Lesson> updateLesson(@PathVariable Long lessonId,
                                               @RequestBody Lesson lesson) {
        Lesson existingLesson = lessonService.findById(lessonId);
        if (existingLesson != null) {   // 200, Success Response
            existingLesson.setTitle(lesson.getTitle());
            existingLesson.setDescription(lesson.getDescription());
            Lesson updatedLesson = lessonService.save(existingLesson);
            return ResponseEntity.status(200).body(updatedLesson);
        } else {    // 404, Not Found
            return ResponseEntity.notFound().build();
        }
    }
    // 5. Delete an existing lesson by its ID.
    @DeleteMapping("/{lessonId}")
    public ResponseEntity<Lesson> deleteLesson(@PathVariable Long lessonId) {
        lessonService.deleteById(lessonId);
        return ResponseEntity.noContent().build();  // 204, No Content
    }
}
