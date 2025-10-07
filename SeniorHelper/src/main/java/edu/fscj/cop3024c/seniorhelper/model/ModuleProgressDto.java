package edu.fscj.cop3024c.seniorhelper.model;

import java.util.List;

public class ModuleProgressDto {
    private Long moduleId;
    private String moduleTitle;
    private List<LessonProgressDto> completedLessons;
    private List<LessonProgressDto> remainingLessons;

    public Long getModuleId() { return moduleId; }
    public void setModuleId(Long moduleId) { this.moduleId = moduleId; }

    public String getModuleTitle() { return moduleTitle; }
    public void setModuleTitle(String moduleTitle) { this.moduleTitle = moduleTitle; }

    public List<LessonProgressDto> getCompletedLessons() { return completedLessons; }
    public void setCompletedLessons(List<LessonProgressDto> completedLessons) { this.completedLessons = completedLessons; }

    public List<LessonProgressDto> getRemainingLessons() { return remainingLessons; }
    public void setRemainingLessons(List<LessonProgressDto> remainingLessons) { this.remainingLessons = remainingLessons; }
}
