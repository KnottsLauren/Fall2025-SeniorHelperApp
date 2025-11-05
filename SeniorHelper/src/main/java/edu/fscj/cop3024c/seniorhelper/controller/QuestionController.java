package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.QuestionDto;
import edu.fscj.cop3024c.seniorhelper.service.QuestionService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/modules/{moduleId}/quiz/questions")
public class QuestionController {

    private static final Logger logger = LoggerFactory.getLogger(QuestionController.class);

    private final QuestionService questionService;

    @Autowired
    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    /* ----- Question Endpoints ----- */

    // 1. Create a question with validation and logging
    @PostMapping
    public ResponseEntity<QuestionDto> create(@PathVariable Long moduleId,
                                              @Valid @RequestBody QuestionDto questionDto) {
        long start = System.currentTimeMillis(); // <-- Profiling start
        logger.info("Creating question for moduleId={} with text='{}'", moduleId, questionDto.getText());

        QuestionDto created = questionService.createQuestion(moduleId, questionDto);

        long elapsed = System.currentTimeMillis() - start;
        logger.info("Question created successfully with id={} in {} ms", created.getId(), elapsed);

        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // 2. Retrieve all questions (logging optional)
    @GetMapping
    public ResponseEntity<List<QuestionDto>> getAll(@PathVariable Long moduleId) {
        List<QuestionDto> questions = questionService.findAllQuestions(moduleId);
        return ResponseEntity.ok(questions);
    }

    // 3. Update a question with logging and profiling
    @PutMapping("/{questionId}")
    public ResponseEntity<QuestionDto> update(@PathVariable Long moduleId,
                                              @PathVariable Long questionId,
                                              @Valid @RequestBody QuestionDto questionDto) { 
        long start = System.currentTimeMillis();
        logger.info("Updating question id={} for moduleId={}", questionId, moduleId);

        QuestionDto updated = questionService.updateQuestion(moduleId, questionId, questionDto);

        long elapsed = System.currentTimeMillis() - start;
        logger.info("Question id={} updated successfully in {} ms", questionId, elapsed);

        return ResponseEntity.ok(updated);
    }

    // 4. Delete a question with logging and profiling
    @DeleteMapping("/{questionId}")
    public ResponseEntity<Void> delete(@PathVariable Long moduleId,
                                       @PathVariable Long questionId) {
        long start = System.currentTimeMillis();
        logger.info("Deleting question id={} for moduleId={}", questionId, moduleId);

        questionService.deleteQuestion(moduleId, questionId);

        long elapsed = System.currentTimeMillis() - start;
        logger.info("Question id={} deleted successfully in {} ms", questionId, elapsed);

        return ResponseEntity.noContent().build();
    }
}
