package edu.fscj.cop3024c.seniorhelper.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "questions")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "question_id", nullable = false)
    private Long id;

    @Column(name = "text", nullable = false)
    private String text;

    // Many questions belong to one quiz.
    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

    // One question can have many answers.
    @OneToMany(mappedBy = "question")
    private List<Answer> answers;
}