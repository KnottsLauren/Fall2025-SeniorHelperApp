package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.model.ProgressDto;
import edu.fscj.cop3024c.seniorhelper.service.AuthService;
import edu.fscj.cop3024c.seniorhelper.service.ProgressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.profiler.Profiler;
import org.slf4j.profiler.TimeInstrument;

@RestController
@RequestMapping("/api")
public class ProgressController {
    private static final String AUTH_HEADER = "X-AUTH-TOKEN";
    private final ProgressService progressService;
    private final AuthService authService;
    private static final Logger logger = LoggerFactory.getLogger(ProgressController.class);
    public ProgressController(ProgressService progressService, AuthService authService) {
        this.progressService = progressService;
        this.authService = authService;
    }

    // Return full lesson/quiz list for the user (with flags that indicate if they're completed or not).
    @GetMapping("/progress")
    public ResponseEntity<ProgressDto> overallProgress(
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {
        User me = authService.requireUserByToken(token);
        return ResponseEntity.ok(progressService.overall(me));
    }

    // Complete a lesson (with logging)
    @PostMapping("/modules/{moduleId}/lessons/{lessonId}/complete")
    public ResponseEntity<Void> completeLesson(
            @PathVariable Integer moduleId,
            @PathVariable Integer lessonId,
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {
        Profiler profiler = new Profiler("completeLesson");
        profiler.start("progressService.complete");
        try {
            // Require a valid user for this token
            User me = authService.requireUserByToken(token);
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
            @PathVariable Integer lessonId,
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {
        Profiler profiler = new Profiler("uncompleteLesson");
        profiler.start("progressService.uncomplete");
        try {
            // Require a valid user for this token
            User me = authService.requireUserByToken(token);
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
            @PathVariable Integer quizId,
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {
        User me = authService.requireUserByToken(token);
        progressService.completeQuiz(moduleId, quizId, me);
        return ResponseEntity.noContent().build();
    }

    // Un-complete a quiz
    @DeleteMapping("/modules/{moduleId}/quiz/{quizId}/complete")
    public ResponseEntity<Void> uncompleteQuiz(
            @PathVariable Integer moduleId,
            @PathVariable Integer quizId,
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {
        User me = authService.requireUserByToken(token);
        progressService.uncompleteQuiz(moduleId, quizId, me);
        return ResponseEntity.noContent().build();
    }
}
