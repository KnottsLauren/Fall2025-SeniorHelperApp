package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.model.ProgressDto;
import edu.fscj.cop3024c.seniorhelper.service.AuthService;
import edu.fscj.cop3024c.seniorhelper.service.ProgressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProgressController {

    private static final String AUTH_HEADER = "X-AUTH-TOKEN";
    private final ProgressService progressService;
    private final AuthService authService;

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

    // Complete a lesson
    @PostMapping("/modules/{moduleId}/lessons/{lessonId}/complete")
    public ResponseEntity<Void> completeLesson(
            @PathVariable Long moduleId,
            @PathVariable Long lessonId,
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {
        User me = authService.requireUserByToken(token);
        progressService.complete(moduleId, lessonId, me);
        return ResponseEntity.noContent().build();
    }

    // Un-complete a lesson
    @DeleteMapping("/modules/{moduleId}/lessons/{lessonId}/complete")
    public ResponseEntity<Void> uncompleteLesson(
            @PathVariable Long moduleId,
            @PathVariable Long lessonId,
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {
        User me = authService.requireUserByToken(token);
        progressService.uncomplete(moduleId, lessonId, me);
        return ResponseEntity.noContent().build();
    }

    // Complete a quiz
    @PostMapping("/modules/{moduleId}/quiz/{quizId}/complete")
    public ResponseEntity<Void> completeQuiz(
            @PathVariable Long moduleId,
            @PathVariable Long quizId,
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {

        User me = authService.requireUserByToken(token);
        progressService.completeQuiz(moduleId, quizId, me);
        return ResponseEntity.noContent().build();
    }

    // Un-complete a quiz
    @DeleteMapping("/modules/{moduleId}/quiz/{quizId}/complete")
    public ResponseEntity<Void> uncompleteQuiz(
            @PathVariable Long moduleId,
            @PathVariable Long quizId,
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {

        User me = authService.requireUserByToken(token);
        progressService.uncompleteQuiz(moduleId, quizId, me);
        return ResponseEntity.noContent().build();
    }
}
