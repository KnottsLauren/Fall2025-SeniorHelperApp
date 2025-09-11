package edu.fscj.cop3024c.seniorhelper.model;

import java.util.Set;

public class ProgressDto {
    private Long moduleId;
    private Set<Long> completedLessonIds;
    private int totalLessons;
    private boolean completed;

    public ProgressDto(Long moduleId, Set<Long> completedLessonIds, int totalLessons) {
        this.moduleId = moduleId;
        this.completedLessonIds = completedLessonIds;
        this.totalLessons = totalLessons;
        this.completed = totalLessons > 0 && completedLessonIds.size() == totalLessons;
    }

    public Long getModuleId() { return moduleId; }
    public Set<Long> getCompletedLessonIds() { return completedLessonIds; }
    public int getTotalLessons() { return totalLessons; }
    public boolean isCompleted() { return completed; }
}
