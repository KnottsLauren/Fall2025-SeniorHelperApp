package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.AnswerDto;
import edu.fscj.cop3024c.seniorhelper.service.AnswerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
// @RequestMapping("/api/modules/{moduleId}/lessons/{lessonId}/quizzes/{quizId}/questions/{questionId}/answers")
@RequestMapping("/api/modules/{moduleId}/quiz/questions/{questionId}/answers")
public class AnswerController {

    private final AnswerService answerService;

    public AnswerController(AnswerService answerService) { this.answerService = answerService; }

    /* ----- Answer Endpoints ----- */
    @PostMapping
    public ResponseEntity<AnswerDto> create(@PathVariable Long moduleId, @PathVariable Long questionId,
                                            @RequestBody AnswerDto dto) {
        AnswerDto created = answerService.createAnswer(moduleId, questionId, dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AnswerDto>> getAnswers(@PathVariable Long moduleId, @PathVariable Long questionId) {
        List<AnswerDto> answers = answerService.findAnswersByQuestion(moduleId, questionId);
        return new ResponseEntity<>(answers, HttpStatus.OK);
    }

    @PutMapping("/{answerId}")
    public ResponseEntity<AnswerDto> updateAnswer(@PathVariable Long moduleId, @PathVariable Long questionId,
                                                  @PathVariable Long answerId, @RequestBody AnswerDto dto) {
        AnswerDto updated = answerService.updateAnswer(moduleId, questionId, answerId, dto);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{answerId}")
    public ResponseEntity<Void> deleteAnswer(@PathVariable Long moduleId, @PathVariable Long questionId,
                                             @PathVariable Long answerId) {
        answerService.deleteAnswer(moduleId, questionId, answerId);
        return ResponseEntity.noContent().build();
    }
}