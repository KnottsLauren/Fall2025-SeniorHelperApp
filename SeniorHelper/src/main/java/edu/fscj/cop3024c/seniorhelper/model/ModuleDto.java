package edu.fscj.cop3024c.seniorhelper.model;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class ModuleDto {
    private Long id;

    @NotBlank(message = "title is required")
    private String title;

    private String description;
    private List<LessonDto> lessons;
    private QuizDto quiz;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<LessonDto> getLessons() { return lessons; }
    public void setLessons(List<LessonDto> lessons) { this.lessons = lessons; }

    public QuizDto getQuiz() { return quiz; }
    public void setQuiz(QuizDto quiz) { this.quiz = quiz; }
}