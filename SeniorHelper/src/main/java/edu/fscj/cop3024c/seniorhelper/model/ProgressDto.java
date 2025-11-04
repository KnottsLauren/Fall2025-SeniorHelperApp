package edu.fscj.cop3024c.seniorhelper.model;

import java.util.List;

public class ProgressDto {

    private Integer userId;
    private List<Module> modules;

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public List<Module> getModules() { return modules; }
    public void setModules(List<Module> modules) { this.modules = modules; }

    // Module ======================================
    public static class Module {
        private Long moduleId;
        private String moduleTitle;
        private List<Lesson> lessons;

        private Quiz quiz;

        public Long getModuleId() { return moduleId; }
        public void setModuleId(Long moduleId) { this.moduleId = moduleId; }

        public String getModuleTitle() { return moduleTitle; }
        public void setModuleTitle(String moduleTitle) { this.moduleTitle = moduleTitle; }

        public List<Lesson> getLessons() { return lessons; }
        public void setLessons(List<Lesson> lessons) { this.lessons = lessons; }

        public Quiz getQuiz() { return quiz; }
        public void setQuiz(Quiz quiz) { this.quiz = quiz; }
    }

    // Lesson ================================================
    public static class Lesson {
        private Long id;
        private String title;
        private boolean completed;

        public Lesson() {}
        public Lesson(Long id, String title, boolean completed) {
            this.id = id;
            this.title = title;
            this.completed = completed;
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public boolean isCompleted() { return completed; }
        public void setCompleted(boolean completed) { this.completed = completed; }
    }

    // Quiz ======================================================
    public static class Quiz {
        private Long id;
        private String name;
        private boolean completed;

        public Quiz() {}
        public Quiz(Long id, String name, boolean completed) {
            this.id = id;
            this.name = name;
            this.completed = completed;
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public boolean isCompleted() { return completed; }
        public void setCompleted(boolean completed) { this.completed = completed; }
    }
}
