package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.model.LessonDto;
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
    public List<LessonDto> getLessonsByModuleId(@PathVariable Long moduleId) {
        return lessonService.findLessonsByModuleId(moduleId);
    }
    // 2. Retrieve lesson within a module.
    @GetMapping("/{lessonId}")
    public ResponseEntity<LessonDto> getLessonInModule(@PathVariable Long moduleId,
                                                       @PathVariable Long lessonId) {
        LessonDto foundLesson = lessonService.findLessonById(moduleId, lessonId);
        return ResponseEntity.ok(foundLesson);
    }
    // 3. Create a new lesson.
    @PostMapping
    public ResponseEntity<LessonDto> createLesson(@PathVariable Long moduleId,
                                                  @RequestBody LessonDto lessonDto) {
        LessonDto createdLesson = lessonService.createLesson(moduleId, lessonDto);
        return ResponseEntity.status(201).body(createdLesson);
        // or return new ResponseEntity<>(createdLesson, HttpStatus.CREATED);
    }
    // 4. Update existing lesson.
    @PutMapping("/{lessonId}")
    public ResponseEntity<LessonDto> updateLesson(@PathVariable Long moduleId,
                                                  @PathVariable Long lessonId,
                                                  @RequestBody LessonDto lessonDto) {
        LessonDto updatedLesson = lessonService.updateLesson(moduleId, lessonId, lessonDto);
        return ResponseEntity.ok(updatedLesson);
    }
    // 5. Delete lesson by its ID.
    @DeleteMapping("/{lessonId}")
    public ResponseEntity<Void> deleteLesson(@PathVariable Long moduleId,
                                             @PathVariable Long lessonId) {
        lessonService.deleteById(moduleId, lessonId);
        return ResponseEntity.noContent().build();
    }
}
