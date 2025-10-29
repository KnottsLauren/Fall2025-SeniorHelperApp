package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.QuestionDto;
import edu.fscj.cop3024c.seniorhelper.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
// @RequestMapping("/api/modules/{moduleId}/lessons/{lessonId}/quizzes/{quizId}/questions")
@RequestMapping("/api/modules/{moduleId}/quiz/questions")
public class QuestionController {

    private final QuestionService questionService;

    @Autowired
    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public ResponseEntity<QuestionDto> create(@PathVariable Long moduleId,
                                              @RequestBody QuestionDto questionDto) {
        QuestionDto created = questionService.createQuestion(moduleId, questionDto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<QuestionDto>> getAll(@PathVariable Long moduleId) {
        List<QuestionDto> questions = questionService.findAllQuestions(moduleId);
        return ResponseEntity.ok(questions);
    }

    @PutMapping("/{questionId}")
    public ResponseEntity<QuestionDto> update(@PathVariable Long moduleId,
                                              @PathVariable Long questionId,
                                              @RequestBody QuestionDto questionDto) {
        QuestionDto updated = questionService.updateQuestion(moduleId, questionId, questionDto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{questionId}")
    public ResponseEntity<Void> delete(@PathVariable Long moduleId,
                                       @PathVariable Long questionId) {
        questionService.deleteQuestion(moduleId, questionId);
        return ResponseEntity.noContent().build();
    }

//    @Autowired
//    private final QuestionService questionService;
//    public QuestionController(QuestionService questionService) { this.questionService = questionService; }
//
//    // Question Endpoints
//    // 1. Create a new question
//    @PostMapping
//    public ResponseEntity<QuestionDto> create(@PathVariable Long moduleId, @PathVariable Long lessonId,
//                                              @PathVariable Long quizId, @RequestBody QuestionDto questionDto) {
//        QuestionDto createdQuestion = questionService.createQuestion(moduleId, lessonId, quizId, questionDto);
//        return new ResponseEntity<>(createdQuestion, HttpStatus.CREATED);
//    }
//    // 2. Retrieve all questions - retrieving by 1 question is not efficient.
//    @GetMapping
//    public ResponseEntity<List<QuestionDto>> getAll(@PathVariable Long moduleId, @PathVariable Long lessonId,
//                                                    @PathVariable Long quizId) {
//        List<QuestionDto> questions = questionService.findAllQuestions(moduleId, lessonId, quizId);
//        return ResponseEntity.ok(questions);
//    }
//    // 3. Update a question.
//    @PutMapping("/{questionId}")
//    public ResponseEntity<QuestionDto> update(@PathVariable Long moduleId, @PathVariable Long lessonId,
//                                              @PathVariable Long quizId, @PathVariable Long questionId,
//                                              @RequestBody QuestionDto questionDto) {
//        QuestionDto updatedQuestion = questionService.updateQuestion(moduleId, lessonId, quizId, questionId, questionDto);
//        return ResponseEntity.ok(updatedQuestion);
//    }
//    // 4. Delete a question.
//    @DeleteMapping("/{questionId}")
//    public ResponseEntity<Void> delete(@PathVariable Long moduleId, @PathVariable Long lessonId,
//                                       @PathVariable Long quizId, @PathVariable Long questionId) {
//        questionService.deleteQuestion(moduleId, lessonId, quizId, questionId);
//        return ResponseEntity.noContent().build();
//    }
}
