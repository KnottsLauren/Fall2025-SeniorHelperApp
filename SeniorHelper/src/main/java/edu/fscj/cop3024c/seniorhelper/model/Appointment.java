/*package edu.fscj.cop3024c.seniorhelper.model;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class Appointment {
    private Integer id;

    @NotBlank @Size(max = 120)
    private String title;

    @Size(max = 500)
    private String notes;

    @NotNull @FutureOrPresent
    private LocalDateTime start;

    @NotNull @FutureOrPresent
    private LocalDateTime end;

    @Size(max = 120)
    private String location;

    public Appointment() {}
    public Appointment(Integer id, String title, String notes, LocalDateTime start, LocalDateTime end, String location) {
        this.id = id; this.title = title; this.notes = notes; this.start = start; this.end = end; this.location = location;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public LocalDateTime getStart() { return start; }
    public void setStart(LocalDateTime start) { this.start = start; }
    public LocalDateTime getEnd() { return end; }
    public void setEnd(LocalDateTime end) { this.end = end; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
*/