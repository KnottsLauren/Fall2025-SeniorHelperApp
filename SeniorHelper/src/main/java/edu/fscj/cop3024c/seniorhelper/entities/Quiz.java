package edu.fscj.cop3024c.seniorhelper.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.Fetch;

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

    // One Quiz belongs to one Module
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "module_id")
    private Module module;


//    // One quiz belongs to one lesson, one lesson has one quiz.
//    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)
//    @JoinColumn(name = "lesson_id")
//    private Lesson lesson;

    // One quiz has many questions.
    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Question> questions = new ArrayList<>();

    // Constructors
    public Quiz() {}
    public Quiz(String name, Module module) {
        this.name = name;
        this.module = module;
    }
//    public Quiz(String name, Lesson lesson) {
//        this.name = name;
//        this.lesson = lesson;
//    }
    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Module getModule() { return module; }
    public void setModule(Module module) { this.module = module; }

//    public Lesson getLesson() { return lesson; }
//    public void setLesson(Lesson lesson) { this.lesson = lesson; }

    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
}