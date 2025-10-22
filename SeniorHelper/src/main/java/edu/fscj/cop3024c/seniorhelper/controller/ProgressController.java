package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.model.OverallProgressDto;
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

    // Overall: modules with completed + remaining lessons
    @GetMapping("/progress")
    public ResponseEntity<OverallProgressDto> overallProgress(
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {

        // Require a valid user for this token (throws 401 if invalid/missing)
        User me = authService.requireUserByToken(token);

        return ResponseEntity.ok(progressService.overall(me));
    }

    // Mark a lesson complete → 204 No Content
    @PostMapping("/modules/{moduleId}/lessons/{lessonId}/complete")
    public ResponseEntity<Void> completeLesson(
            @PathVariable Long moduleId,
            @PathVariable Long lessonId,
            @RequestHeader(name = AUTH_HEADER, required = false) String token) {

        // Require a valid user for this token
        User me = authService.requireUserByToken(token);

        progressService.complete(moduleId, lessonId, me);
        return ResponseEntity.noContent().build();
    }
}
