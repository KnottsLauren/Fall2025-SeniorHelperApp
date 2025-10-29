package edu.fscj.cop3024c.seniorhelper.model;

import jakarta.validation.constraints.NotBlank;
import java.util.*;

public class LessonDto {
    private Long id;

    @NotBlank(message = "title is required")
    private String title;

    private String description;
    // private List<QuizDto> quizzes;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

//    public List<QuizDto> getQuizzes() { return quizzes; }
//    public void setQuizzes(List<QuizDto> quizzes) { this.quizzes = quizzes; }
}