package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.LessonDto;
import edu.fscj.cop3024c.seniorhelper.service.LessonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

@RestController
@RequestMapping("/api/modules/{moduleId}/lessons")
public class LessonController {

    @Autowired
    private final LessonService lessonService;
    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    private static final Logger logger = LoggerFactory.getLogger(LessonController.class);

    /* ----- Lesson Endpoints ----- */
    // 1. Retrieve existing lessons by module.
    @GetMapping
    public List<LessonDto> getLessonsByModuleId(@PathVariable Long moduleId) {
        logger.info("Fetching all lessons for module ID: {}...", moduleId);
        List<LessonDto> lessons = lessonService.findLessonsByModuleId(moduleId);
        logger.debug("Found {} lessons for module ID: {}", lessons.size(), moduleId);
        return lessons;
        // return lessonService.findLessonsByModuleId(moduleId);
    }
    // 2. Retrieve lesson within a module.
    @GetMapping("/{lessonId}")
    public ResponseEntity<LessonDto> getLessonInModule(@PathVariable Long moduleId,
                                                       @PathVariable Long lessonId) {
        logger.info("Fetching lesson ID {} in module ID {}", lessonId, moduleId);
        LessonDto foundLesson = lessonService.findLessonById(moduleId, lessonId);
        logger.debug("Successfully fetched lesson: {}", foundLesson);
        return ResponseEntity.ok(foundLesson);
    }
    // 3. Create a new lesson.
    @PostMapping
    public ResponseEntity<LessonDto> createLesson(@PathVariable Long moduleId,
                                                  @RequestBody LessonDto lessonDto) {
        logger.info("Attempting to create a new lesson in module ID {}", moduleId);
        LessonDto createdLesson = lessonService.createLesson(moduleId, lessonDto);
        logger.info("Successfully created lesson with ID: {}", createdLesson.getId());
        return ResponseEntity.status(201).body(createdLesson);
    }
    // 4. Update existing lesson.
    @PutMapping("/{lessonId}")
    public ResponseEntity<LessonDto> updateLesson(@PathVariable Long moduleId,
                                                  @PathVariable Long lessonId,
                                                  @RequestBody LessonDto lessonDto) {
        logger.info("Updating lesson ID {} in module ID {}", lessonId, moduleId);
        LessonDto updatedLesson = lessonService.updateLesson(moduleId, lessonId, lessonDto);
        logger.info("Successfully updated lesson ID {} in module ID {}", lessonId, moduleId);
        return ResponseEntity.ok(updatedLesson);
    }
    // 5. Delete lesson by its ID.
    @DeleteMapping("/{lessonId}")
    public ResponseEntity<Void> delete(@PathVariable Long moduleId,
                                       @PathVariable Long lessonId) {
        logger.debug("Attempting to delete lesson ID {} from module ID {}", lessonId, moduleId);
        lessonService.deleteLesson(moduleId, lessonId);
        logger.info("Successfully deleted lesson with ID {} from module ID {}", lessonId, moduleId);
        return ResponseEntity.noContent().build();
    }
}