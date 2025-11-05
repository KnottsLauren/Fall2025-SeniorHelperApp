package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.AnswerDto;
import edu.fscj.cop3024c.seniorhelper.service.AnswerService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/modules/{moduleId}/quiz/questions/{questionId}/answers")
public class AnswerController {

    private static final Logger logger = LoggerFactory.getLogger(AnswerController.class);

    private final AnswerService answerService;

    public AnswerController(AnswerService answerService) {
        this.answerService = answerService;
    }

    /* ----- Answer Endpoints ----- */

    // Create Answer with validation & logging
    @PostMapping
    public ResponseEntity<AnswerDto> create(@PathVariable Long moduleId,
                                            @PathVariable Long questionId,
                                            @Valid @RequestBody AnswerDto dto) {
        long start = System.currentTimeMillis();
        logger.info("Creating answer for moduleId={}, questionId={}, text='{}'", moduleId, questionId, dto.getText());

        AnswerDto created = answerService.createAnswer(moduleId, questionId, dto);

        long elapsed = System.currentTimeMillis() - start;
        logger.info("Answer created successfully with id={} in {} ms", created.getId(), elapsed);

        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // Retrieve all answers (logging optional)
    @GetMapping
    public ResponseEntity<List<AnswerDto>> getAnswers(@PathVariable Long moduleId, @PathVariable Long questionId) {
        List<AnswerDto> answers = answerService.findAnswersByQuestion(moduleId, questionId);
        return new ResponseEntity<>(answers, HttpStatus.OK);
    }

    // Update answer with logging & profiling
    @PutMapping("/{answerId}")
    public ResponseEntity<AnswerDto> updateAnswer(@PathVariable Long moduleId,
                                                  @PathVariable Long questionId,
                                                  @PathVariable Long answerId,
                                                  @Valid @RequestBody AnswerDto dto) {
        long start = System.currentTimeMillis();
        logger.info("Updating answer id={} for moduleId={}, questionId={}", answerId, moduleId, questionId);

        AnswerDto updated = answerService.updateAnswer(moduleId, questionId, answerId, dto);

        long elapsed = System.currentTimeMillis() - start;
        logger.info("Answer id={} updated successfully in {} ms", answerId, elapsed);

        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // Delete answer with logging & profiling
    @DeleteMapping("/{answerId}")
    public ResponseEntity<Void> deleteAnswer(@PathVariable Long moduleId,
                                             @PathVariable Long questionId,
                                             @PathVariable Long answerId) {
        long start = System.currentTimeMillis();
        logger.info("Deleting answer id={} for moduleId={}, questionId={}", answerId, moduleId, questionId);

        answerService.deleteAnswer(moduleId, questionId, answerId);

        long elapsed = System.currentTimeMillis() - start;
        logger.info("Answer id={} deleted successfully in {} ms", answerId, elapsed);

        return ResponseEntity.noContent().build();
    }
}
