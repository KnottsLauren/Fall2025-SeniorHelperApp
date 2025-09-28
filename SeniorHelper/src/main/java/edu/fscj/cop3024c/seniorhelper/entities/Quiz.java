package edu.fscj.cop3024c.seniorhelper.entities;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "quizzes")
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "quiz_id", nullable = false)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    // One quiz belongs to one lesson, one lesson has one quiz.
    @ManyToOne
    @JoinColumn(name = "lesson_id")
    private Lesson lesson;

    // One quiz has many questions.
    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL,
            orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Question> questions = new ArrayList<>();

    // Constructors
    public Quiz() {}
    public Quiz(String name, Lesson lesson) {
        this.name = name;
        this.lesson = lesson;
    }
//    public Quiz(Long id, String name, Lesson lesson, List<Question> questions) {
//        this.id = id;
//        this.name = name;
//        this.lesson = lesson;
//        this.questions = questions;
//    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Lesson getLesson() { return lesson; }
    public void setLesson(Lesson lesson) { this.lesson = lesson; }

    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
}