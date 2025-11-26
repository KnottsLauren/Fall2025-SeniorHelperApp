package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.model.ProgressDto;
import edu.fscj.cop3024c.seniorhelper.service.ProgressService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.profiler.Profiler;
import org.slf4j.profiler.TimeInstrument;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProgressController {

    private final ProgressService progressService;
    private static final Logger logger = LoggerFactory.getLogger(ProgressController.class);

    public ProgressController(ProgressService progressService) {
        this.progressService = progressService;
    }

    // fetch the authenticated domain User (set in TokenAuthFilter)
    private User currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return null;

        Object details = auth.getDetails();
        if (details instanceof User u) return u;

        return null;
    }

    // Return full lesson/quiz list for the user (with flags that indicate if they're completed or not).
    @GetMapping("/progress")
    public ResponseEntity<ProgressDto> overallProgress() {
        User me = currentUser();
        return ResponseEntity.ok(progressService.overall(me));
    }

    // Complete a lesson (with logging)
    @PostMapping("/modules/{moduleId}/lessons/{lessonId}/complete")
    public ResponseEntity<Void> completeLesson(
            @PathVariable Integer moduleId,
            @PathVariable Integer lessonId
    ) {
        Profiler profiler = new Profiler("completeLesson");
        profiler.start("progressService.complete");
        try {
            User me = currentUser();
            logger.info("Lesson completion requested by user: {} (moduleId={}, lessonId={})",
                    me.getUsername(), moduleId, lessonId);
            progressService.complete(moduleId, lessonId, me);
            logger.info("Lesson marked complete successfully: user={}, moduleId={}, lessonId={}",
                    me.getUsername(), moduleId, lessonId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            logger.error("Error completing lesson (moduleId={}, lessonId={}): {}",
                    moduleId, lessonId, e.getMessage());
            throw e;
        } finally {
            TimeInstrument ti = profiler.stop();
            ti.print();
        }
    }

    // Un-complete a lesson
    @DeleteMapping("/modules/{moduleId}/lessons/{lessonId}/complete")
    public ResponseEntity<Void> uncompleteLesson(
            @PathVariable Integer moduleId,
            @PathVariable Integer lessonId
    ) {
        Profiler profiler = new Profiler("uncompleteLesson");
        profiler.start("progressService.uncomplete");
        try {
            User me = currentUser();
            logger.info("Lesson un-completion requested by user: {} (moduleId={}, lessonId={})",
                    me.getUsername(), moduleId, lessonId);
            progressService.uncomplete(moduleId, lessonId, me);
            logger.info("Lesson marked un-complete successfully: user={}, moduleId={}, lessonId={}",
                    me.getUsername(), moduleId, lessonId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            logger.error("Error un-completing lesson (moduleId={}, lessonId={}): {}",
                    moduleId, lessonId, e.getMessage());
            throw e;
        } finally {
            TimeInstrument ti = profiler.stop();
            ti.print();
        }
    }

    // Complete a quiz
    @PostMapping("/modules/{moduleId}/quiz/{quizId}/complete")
    public ResponseEntity<Void> completeQuiz(
            @PathVariable Integer moduleId,
            @PathVariable Integer quizId
    ) {
        User me = currentUser();
        progressService.completeQuiz(moduleId, quizId, me);
        return ResponseEntity.noContent().build();
    }

    // Un-complete a quiz
    @DeleteMapping("/modules/{moduleId}/quiz/{quizId}/complete")
    public ResponseEntity<Void> uncompleteQuiz(
            @PathVariable Integer moduleId,
            @PathVariable Integer quizId
    ) {
        User me = currentUser();
        progressService.uncompleteQuiz(moduleId, quizId, me);
        return ResponseEntity.noContent().build();
    }
}
