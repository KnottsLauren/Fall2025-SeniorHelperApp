package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.entities.LessonCompletion;
import edu.fscj.cop3024c.seniorhelper.model.ProgressDto;
import edu.fscj.cop3024c.seniorhelper.repository.LessonCompletionRepository;
import edu.fscj.cop3024c.seniorhelper.repository.LessonRepository;
import edu.fscj.cop3024c.seniorhelper.repository.ModuleRepository;
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class ProgressService {

    private final LessonCompletionRepository completions;
    private final LessonRepository lessons;
    private final ModuleRepository modules;

    public ProgressService(LessonCompletionRepository completions,
                           LessonRepository lessons,
                           ModuleRepository modules) {
        this.completions = completions;
        this.lessons = lessons;
        this.modules = modules;
    }

    private Module requireModule(Long moduleId) {
        return modules.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Module not found"));
    }

    private Lesson requireLessonInModule(Long moduleId, Long lessonId) {
        var module = requireModule(moduleId);
        var lesson = lessons.findById(lessonId)
                .orElseThrow(() -> new NotFoundException("Lesson not found"));
        if (!lesson.getModule().getId().equals(module.getId())) {
            throw new NotFoundException("Lesson not in module");
        }
        return lesson;
    }

    // Mark lesson complete (idempotent) and return snapshot.
//    public ProgressDto complete(Long moduleId, Long lessonId, int userId) {
//        var lesson = requireLessonInModule(moduleId, lessonId);
//        completions.findByUserIdAndLesson(userId, lesson)
//                .orElseGet(() -> completions.save(new LessonCompletion(userId, lesson)));
//        return snapshot(moduleId, userId);
//    }

    // Build progress snapshot for a user+module.
    public ProgressDto snapshot(Long moduleId, String userId) {
        var done = completions.findByUserIdAndLesson_Module_Id(userId, moduleId);
        Set<Long> completedIds = new HashSet<>(done.stream()
                .map(c -> c.getLesson().getId())
                .collect(Collectors.toSet()));
        int total = lessons.findByModuleId(moduleId).size();
        return new ProgressDto(moduleId, completedIds, total);
    }
}