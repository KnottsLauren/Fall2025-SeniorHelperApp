package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.model.QuizDto;
import edu.fscj.cop3024c.seniorhelper.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/modules/{moduleId}/quiz")
public class QuizController {

    @Autowired private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    private static final Logger logger = LoggerFactory.getLogger(QuizController.class);

    /* ----- Quiz Endpoints ----- */
    // 1. Create a new quiz.
    @PostMapping
    public ResponseEntity<QuizDto> create(@PathVariable Long moduleId,
                                          @Valid @RequestBody QuizDto quizDto) {
        logger.info("Attempting to create a new quiz in module ID {}", moduleId);
        try {
            QuizDto created = quizService.createQuiz(moduleId, quizDto);
            logger.info("Successfully created a new quiz with ID {} in module {}", created.getId(), moduleId);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (NotFoundException e) {
            logger.error("Error creating a new quiz in module ID {}, {}", moduleId, e.getMessage());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    // 2. Retrieve an existing quiz.
    @GetMapping
    public ResponseEntity<QuizDto> getQuiz(@PathVariable Long moduleId) {
        QuizDto quiz = quizService.findQuiz(moduleId);
        return ResponseEntity.status(HttpStatus.OK).body(quiz);
    }
    // 3. Update an existing quiz.
    @PutMapping
    public ResponseEntity<QuizDto> update(@PathVariable Long moduleId,
                                          @RequestBody QuizDto quizDto) {
        logger.info("Attempting to update quiz in module ID {}", moduleId);
        try {
            QuizDto updated = quizService.updateQuiz(moduleId, quizDto);
            logger.info("Successfully updated quiz with ID {} in module {}", updated.getId(), moduleId);
            return ResponseEntity.status(HttpStatus.OK).body(updated);
        } catch (NotFoundException e) {
            logger.error("Error updating quiz in module ID {}, {}", moduleId, e.getMessage());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    // 4. Delete a quiz.
    @DeleteMapping
    public ResponseEntity<QuizDto> delete(@PathVariable Long moduleId) {
        logger.debug("Attempting to delete quiz from module ID {}", moduleId);
        try {
            quizService.deleteQuiz(moduleId);
            logger.info("Successfully deleted quiz from module ID {}", moduleId);
            return ResponseEntity.noContent().build();
        } catch (NotFoundException e) {
            logger.error("Error deleting quiz in module ID {}, {}", moduleId, e.getMessage());
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}