package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.LessonCompletion;
import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.model.LessonBriefDto;
import edu.fscj.cop3024c.seniorhelper.model.ModuleProgressDto;
import edu.fscj.cop3024c.seniorhelper.model.OverallProgressDto;
import edu.fscj.cop3024c.seniorhelper.repository.LessonCompletionRepository;
import edu.fscj.cop3024c.seniorhelper.repository.LessonRepository;
import edu.fscj.cop3024c.seniorhelper.repository.ModuleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ProgressService {

    private final ModuleRepository moduleRepository;
    private final LessonRepository lessonRepository;
    private final LessonCompletionRepository lessonCompletionRepository;

    public ProgressService(ModuleRepository moduleRepository,
                           LessonRepository lessonRepository,
                           LessonCompletionRepository lessonCompletionRepository) {
        this.moduleRepository = moduleRepository;
        this.lessonRepository = lessonRepository;
        this.lessonCompletionRepository = lessonCompletionRepository;
    }

    /** Overall progress: modules with completed/remaining lessons (id + title only). */
    @Transactional(readOnly = true)
    public OverallProgressDto overall(User user) {
        List<Module> allModules = moduleRepository.findAll();

        // All completions for this user → set of lesson IDs
        Set<Long> completedIds = lessonCompletionRepository.findAllByUserId(user.getId())
                .stream()
                .map(c -> c.getLesson().getId())
                .collect(Collectors.toSet());

        List<ModuleProgressDto> modules = new ArrayList<>();

        for (Module m : allModules) {
            List<Lesson> lessons = (m.getLessons() != null) ? m.getLessons() : List.of();

            List<LessonBriefDto> completed = lessons.stream()
                    .filter(lsn -> completedIds.contains(lsn.getId()))
                    .map(lsn -> new LessonBriefDto(lsn.getId(), lsn.getTitle()))
                    .collect(Collectors.toList());

            List<LessonBriefDto> remaining = lessons.stream()
                    .filter(lsn -> !completedIds.contains(lsn.getId()))
                    .map(lsn -> new LessonBriefDto(lsn.getId(), lsn.getTitle()))
                    .collect(Collectors.toList());

            ModuleProgressDto mp = new ModuleProgressDto();
            mp.setModuleId(m.getId());
            mp.setModuleTitle(m.getTitle());
            mp.setCompletedLessons(completed);
            mp.setRemainingLessons(remaining);

            modules.add(mp);
        }

        OverallProgressDto dto = new OverallProgressDto();
        dto.setUserId(user.getId());
        dto.setModules(modules);
        return dto;
    }

    /** Mark a lesson complete (idempotent), still need moduleId + lessonId. */
    @Transactional
    public void complete(Long moduleId, Long lessonId, User user) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Unable to locate 'Module' associated with ID: " + moduleId));

        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new NotFoundException("Unable to locate 'Lesson' associated with ID: " + lessonId));

        if (lesson.getModule() == null || !Objects.equals(lesson.getModule().getId(), module.getId())) {
            throw new NotFoundException("Lesson " + lessonId + " is not part of Module " + moduleId);
        }

        boolean already = lessonCompletionRepository.existsByUserIdAndLessonId(user.getId(), lesson.getId());
        if (!already) {
            LessonCompletion lc = new LessonCompletion();
            lc.setUserId(user.getId());         // matches your entity (Integer userId)
            lc.setLesson(lesson);
            lc.setCompletedAt(Instant.now());
            lessonCompletionRepository.save(lc);
        }
    }
}
