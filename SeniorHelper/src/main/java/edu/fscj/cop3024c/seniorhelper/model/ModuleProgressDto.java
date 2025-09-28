package edu.fscj.cop3024c.seniorhelper.model;

import java.util.List;

public class ModuleProgressDto {
    private Long moduleId;
    private String moduleTitle;
    private List<LessonBriefDto> completedLessons;
    private List<LessonBriefDto> remainingLessons;

    public Long getModuleId() { return moduleId; }
    public void setModuleId(Long moduleId) { this.moduleId = moduleId; }

    public String getModuleTitle() { return moduleTitle; }
    public void setModuleTitle(String moduleTitle) { this.moduleTitle = moduleTitle; }

    public List<LessonBriefDto> getCompletedLessons() { return completedLessons; }
    public void setCompletedLessons(List<LessonBriefDto> completedLessons) { this.completedLessons = completedLessons; }

    public List<LessonBriefDto> getRemainingLessons() { return remainingLessons; }
    public void setRemainingLessons(List<LessonBriefDto> remainingLessons) { this.remainingLessons = remainingLessons; }
}
