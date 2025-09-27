package edu.fscj.cop3024c.seniorhelper.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "care_link",
        uniqueConstraints = @UniqueConstraint(name = "uq_care",
                columnNames = {"caretaker_id","senior_id"}))

public class CareLink {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "caretaker_id")
    private User caretaker;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "senior_id")
    private User senior;

    public Long getId() { return id; }
    public User getCaretaker() { return caretaker; }
    public User getSenior() { return senior; }
    public void setId(Long id) { this.id = id; }
    public void setCaretaker(User caretaker) { this.caretaker = caretaker; }
    public void setSenior(User senior) { this.senior = senior; }
}
