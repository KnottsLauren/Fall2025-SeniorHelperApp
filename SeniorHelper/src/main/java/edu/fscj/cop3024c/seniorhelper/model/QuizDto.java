package edu.fscj.cop3024c.seniorhelper.model;

import java.util.List;

public class QuizDto {
    private Long id;
    private String name;
//    private Long lessonId;
    private List<QuestionDto> questions;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

//    public Long getLessonId() { return lessonId; }
//    public void setLessonId(Long lessonId) { this.lessonId = lessonId; }

    public List<QuestionDto> getQuestions() { return questions; }
    public void setQuestions(List<QuestionDto> questions) { this.questions = questions; }
}