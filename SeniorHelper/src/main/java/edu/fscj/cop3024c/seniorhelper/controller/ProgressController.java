package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.model.ProgressDto;
import edu.fscj.cop3024c.seniorhelper.service.ProgressService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.profiler.Profiler;
import org.slf4j.profiler.TimeInstrument;
import org.springframework.http.ResponseEntity;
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

    // fetch the authenticated domain User
    private User currentUser() {
        var auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.UNAUTHORIZED, "Authentication required");
        }

        // TokenAuthFilter puts User here
        Object principal = auth.getPrincipal();
        if (principal instanceof User u1) return u1;

        throw new org.springframework.web.server.ResponseStatusException(
                org.springframework.http.HttpStatus.UNAUTHORIZED, "Authentication required");
    }

    // --- current user's overall progress
//    @GetMapping("/progress")
//    public ResponseEntity<ProgressDto> overallProgress() {
//        User me = currentUser();
//        return ResponseEntity.ok(progressService.overall(me));
//    }

    // --- progress for a specific senior (admin: any user; caregiver/family: must have CareLink)
    @GetMapping("/progress/seniors/{seniorId}")
    public ResponseEntity<ProgressDto> progressForSenior(@PathVariable Integer seniorId) {
        Profiler profiler = new Profiler("progressForSenior");
        profiler.start("progressService.overallForSenior");
        try {
            User requester = currentUser();
            logger.info("Progress requested by user={} for seniorId={}",
                    requester != null ? requester.getUsername() : "anonymous", seniorId);

            ProgressDto dto = progressService.overallForSenior(seniorId, requester);
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            logger.error("Error fetching progress for seniorId={}: {}", seniorId, e.getMessage());
            throw e;
        } finally {
            TimeInstrument ti = profiler.stop();
            ti.print();
        }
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

    // Uncomplete a quiz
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
