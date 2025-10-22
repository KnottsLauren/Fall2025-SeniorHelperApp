package edu.fscj.cop3024c.seniorhelper.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class AppointmentDto {
    private Integer id;

    @NotBlank
    private String title;

    private String notes;

    @NotNull
    private LocalDateTime start;

    @NotNull
    private LocalDateTime end;

    private String location;

    /** The owning senior's user ID */
    @NotNull
    private Integer seniorId;

    public AppointmentDto() {}

    public AppointmentDto(Integer id, String title, String notes,
                          LocalDateTime start, LocalDateTime end,
                          String location, Integer seniorId) {
        this.id = id;
        this.title = title;
        this.notes = notes;
        this.start = start;
        this.end = end;
        this.location = location;
        this.seniorId = seniorId;
    }

    // getters/setters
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
    public Integer getSeniorId() { return seniorId; }
    public void setSeniorId(Integer seniorId) { this.seniorId = seniorId; }
}
