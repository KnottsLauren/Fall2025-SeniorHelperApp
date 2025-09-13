package edu.fscj.cop3024c.seniorhelper.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "lessons")
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lesson_id", nullable = false)
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    // Many Lessons belong to One Module
    @ManyToOne(fetch = FetchType.LAZY,
                cascade = CascadeType.MERGE)
//                cascade = CascadeType.PERSIST)
    @JoinColumn(name = "module_id", nullable = false)
    private Module module;

    // Constructors
    public Lesson() {}
    public Lesson(String title, String description, Module module) {
        this.title = title;
        this.description = description;
        this.module = module;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Module getModule() { return module; }
    public void setModule(Module module) { this.module = module; }
}