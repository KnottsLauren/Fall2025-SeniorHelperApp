package edu.fscj.cop3024c.seniorhelper.model;

public class AnswerDto {
    public Long id;
    public String text;
    public boolean correct;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public boolean isCorrect() { return correct; }
    public void setCorrect(boolean correct) { this.correct = correct; }
}