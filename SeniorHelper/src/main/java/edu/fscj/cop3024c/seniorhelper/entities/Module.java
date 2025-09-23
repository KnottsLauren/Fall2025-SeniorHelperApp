package edu.fscj.cop3024c.seniorhelper.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "modules")
public class Module {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "module_id", nullable = false)
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description")
    private String description;

    // One Module has many Lessons
    @OneToMany(mappedBy = "module",
            fetch = FetchType.EAGER,
            cascade = CascadeType.ALL,
            orphanRemoval = true)
//            fetch = FetchType.LAZY,
//            cascade = { CascadeType.PERSIST, CascadeType.REMOVE },
//            orphanRemoval = true)
    private List<Lesson> lessons = new ArrayList<>();

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;



    // Constructors
    public Module() {}
    public Module(String title, String description) {
        this.title = title;
        this.description = description;
    }

    // Getters & Setters
    public User getUser() { return user;}
    public void setUser(User user) { this.user = user; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<Lesson> getLessons() { return lessons; }
    public void setLessons(List<Lesson> lessons) {
        this.lessons = lessons;
        if(lessons != null) {
            lessons.forEach(lesson -> lesson.setModule(this));
        }

    }
}