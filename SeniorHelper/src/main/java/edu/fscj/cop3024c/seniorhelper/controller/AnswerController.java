package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.AnswerDto;
import edu.fscj.cop3024c.seniorhelper.service.AnswerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/modules/{moduleId}/lessons/{lessonId}/quizzes/{quizId}/questions/{questionId}/answers")
public class AnswerController {

    @Autowired private final AnswerService answerService;
    public AnswerController(AnswerService answerService) { this.answerService = answerService; }

    // Answer Endpoints
    // 1. Create a new answer.
    @PostMapping
    public ResponseEntity<AnswerDto> create (@PathVariable Long moduleId, @PathVariable Long lessonId,
                                             @PathVariable Long quizId, @PathVariable Long questionId,
                                             @RequestBody AnswerDto answerDto) {
        AnswerDto answer = answerService.createAnswer(moduleId, lessonId, quizId, questionId, answerDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(answer);
    }
    // 2. Get all answers
    @GetMapping
    public ResponseEntity<List<AnswerDto>> getAllAnswers(@PathVariable Long moduleId, @PathVariable Long lessonId,
                                                         @PathVariable Long quizId, @PathVariable Long questionId) {
        List<AnswerDto> answers = answerService.getAllAnswers(moduleId, lessonId, quizId, questionId);
        return ResponseEntity.ok(answers);
    }
    // 3. Get one answer.
    @GetMapping("/{answerId}")
    public ResponseEntity<AnswerDto> getAnswer(@PathVariable Long moduleId, @PathVariable Long lessonId,
                                               @PathVariable Long quizId, @PathVariable Long questionId,
                                               @PathVariable Long answerId) {
        AnswerDto answer = answerService.getAnswer(moduleId, lessonId, quizId, questionId, answerId);
        return ResponseEntity.ok(answer);
    }
    // 4. Update an answer.
    @PutMapping("/{answerId}")
    public ResponseEntity<AnswerDto> update(@PathVariable Long moduleId, @PathVariable Long lessonId,
                                            @PathVariable Long quizId, @PathVariable Long questionId,
                                            @PathVariable Long answerId, @RequestBody AnswerDto answerDto) {
        AnswerDto answer = answerService.updateAnswer(moduleId, lessonId, quizId, questionId, answerId, answerDto);
        return ResponseEntity.ok(answer);
    }
    // 5. Delete an answer.
    @DeleteMapping("/{answerId}")
    public ResponseEntity<Void> delete(@PathVariable Long moduleId, @PathVariable Long lessonId, @PathVariable Long quizId,
                                       @PathVariable Long questionId, @PathVariable Long answerId) {
        answerService.deleteAnswer(moduleId, lessonId, quizId, questionId, answerId);
        return ResponseEntity.noContent().build();
    }
}