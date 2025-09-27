package edu.fscj.cop3024c.seniorhelper.model;

import java.util.List;

public class QuestionDto {
    public Long id;
    public String text;
//    public Long quizId;
    public List<AnswerDto> answers;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

//    public Long getQuizId() { return quizId; }
//    public void setQuizId(Long quizId) { this.quizId = quizId; }

    public List<AnswerDto> getAnswers() { return answers; }
    public void setAnswers(List<AnswerDto> answers) { this.answers = answers; }
}