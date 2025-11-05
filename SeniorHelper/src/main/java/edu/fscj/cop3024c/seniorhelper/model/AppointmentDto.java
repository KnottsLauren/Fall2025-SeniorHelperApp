package edu.fscj.cop3024c.seniorhelper.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentDto {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    // schema read-only so that it doesn't show up in the swagger request body
    @Schema(description = "Short description of the appointment", example = "Doctor Visit")
    private String title;
    private String notes;
    private String location;
    private LocalTime start;
    private LocalTime end;
    private LocalDate start_date;
    private LocalDate end_date;

    public AppointmentDto() { }

    public AppointmentDto(Integer id, String title, String notes, String location, LocalDate start_date, LocalDate end_date, LocalTime start, LocalTime end) {
        this.id = id;
        this.title = title;
        this.notes = notes;
        this.start_date = start_date;
        this.end_date = end_date;
        this.start = start;
        this.end = end;
        this.location = location;
    }


    // getters & setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDate getStartDate() {return start_date;}
    public void setStartDate(LocalDate start_date) {this.start_date = start_date;}

    public LocalDate getEndDate() {return end_date;}
    public void setEndDate(LocalDate end_date) {this.end_date = end_date;}

    public LocalTime getStart() { return start; }
    public void setStart(LocalTime start) { this.start = start; }

    public LocalTime getEnd() { return end; }
    public void setEnd(LocalTime end) { this.end = end; }
}
