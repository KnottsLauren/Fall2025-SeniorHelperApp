package edu.fscj.cop3024c.seniorhelper.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "apt_id", nullable = false)
    private Integer id;

    @NotBlank
    @Column(name = "title", length = 255)
    private String title;

    @Column(name = "notes", length = 1000)
    private String notes;

    @NotNull
    @FutureOrPresent
    @Column(name = "date_start", nullable = false)
    private LocalDate startDate;

    @NotNull
    @Future
    @Column(name = "date_end", nullable = false)
    private LocalDate endDate;

    @Column(name = "time_start")
    private LocalTime start;

    @Column(name = "time_end")
    private LocalTime end;

    @Column(name = "location", length = 255)
    private String location;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "senior_id", nullable = false)
    private User senior;

    // No-args constructor
    public Appointment() { }

    // Constructor without senior
    public Appointment(String title, String notes, LocalDate startDate, LocalDate endDate,
                       LocalTime start, LocalTime end, String location) {
        this.title = title;
        this.notes = notes;
        this.startDate = startDate;
        this.endDate = endDate;
        this.start = start;
        this.end = end;
        this.location = location;
    }

    // Constructor with senior
    public Appointment(String title, String notes, LocalDate startDate, LocalDate endDate,
                       LocalTime start, LocalTime end, String location, User senior) {
        this(title, notes, startDate, endDate, start, end, location);
        this.senior = senior;
    }

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public LocalTime getStart() { return start; }
    public void setStart(LocalTime start) { this.start = start; }

    public LocalTime getEnd() { return end; }
    public void setEnd(LocalTime end) { this.end = end; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public User getSenior() { return senior; }
    public void setSenior(User senior) { this.senior = senior; }
}
