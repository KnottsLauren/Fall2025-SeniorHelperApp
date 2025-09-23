package edu.fscj.cop3024c.seniorhelper.entities;

import jakarta.persistence.*;
import java.util.List;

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
    @OneToOne
    @JoinColumn(name = "lesson_id")
    private Lesson lesson;

    // One quiz has many questions.
    @OneToMany(mappedBy = "quiz",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Question> questions; // TODO: Can be modified
}