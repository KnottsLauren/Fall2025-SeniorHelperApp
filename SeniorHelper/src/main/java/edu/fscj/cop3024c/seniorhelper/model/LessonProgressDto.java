package edu.fscj.cop3024c.seniorhelper.model;

public class LessonProgressDto {
    private Long id;
    private String title;

    public LessonProgressDto() { }
    public LessonProgressDto(Long id, String title) {
        this.id = id;
        this.title = title;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}
