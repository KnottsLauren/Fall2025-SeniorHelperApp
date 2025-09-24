package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.model.ProgressDto;
import edu.fscj.cop3024c.seniorhelper.model.UserDto;
import edu.fscj.cop3024c.seniorhelper.service.AuthService;
import edu.fscj.cop3024c.seniorhelper.service.ProgressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/*
 * Progress endpoints:
 *  - POST /api/modules/{moduleId}/lessons/{lessonId}/complete → mark lesson complete for current user
 *  - GET  /api/modules/{moduleId}/progress                   → progress snapshot for current user
 * User identity comes from X-AUTH-TOKEN via AuthService.me(token).
*/

@RestController
@RequestMapping("/api/modules")
public class ProgressController {

    private static final String AUTH_HEADER = "X-AUTH-TOKEN";

    private final ProgressService progress;
    private final AuthService auth;

    public ProgressController(ProgressService progress, AuthService auth) {
        this.progress = progress;
        this.auth = auth;
    }

//    @PostMapping("/{moduleId}/lessons/{lessonId}/complete")
//    public ResponseEntity<ProgressDto> completeLesson(
//            @PathVariable Long moduleId,
//            @PathVariable Long lessonId,
//            @RequestHeader(name = AUTH_HEADER, required = false) String token) {
//
//        // validates token, throws 401 on failure (handled globally)
//        User me = auth.me(token);
//
//        String userId = String.valueOf(me.getId()); // stable id (e.g., "u-1001")
//        ProgressDto snapshot = progress.complete(moduleId, lessonId, userId);
//        return ResponseEntity.ok(snapshot);
//    }

//    @GetMapping("/{moduleId}/progress")
//    public ResponseEntity<ProgressDto> getProgress(
//            @PathVariable Long moduleId,
//            @RequestHeader(name = AUTH_HEADER, required = false) String token) {
//
//        User me = auth.me(token);
//        Integer userId = me.getId();
//        ProgressDto snapshot = progress.snapshot(moduleId, userId);
//        return ResponseEntity.ok(snapshot);
//    }
}
