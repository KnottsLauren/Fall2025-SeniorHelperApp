package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.model.LessonDto;
import edu.fscj.cop3024c.seniorhelper.repository.LessonRepository;
import edu.fscj.cop3024c.seniorhelper.repository.ModuleRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LessonService {
    @Autowired
    private LessonRepository lessonRepository;
    @Autowired
    private ModuleRepository moduleRepository;

    // 1. Retrieve all lessons within a module.
    public List<LessonDto> findLessonsByModuleId(Long moduleId) {
        List<Lesson> lessons = lessonRepository.findByModuleId(moduleId);
        return lessons.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    // 2. Retrieve lesson within a module.
    public LessonDto findLessonById(Long moduleId, Long lessonId) {
        Lesson findLesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new NotFoundException(
                        "Unable to locate 'Lesson' associated with ID: " + lessonId));

        if (!findLesson.getModule().getId().equals(moduleId)) {
            throw new NotFoundException(
                        "Unable to locate 'Lesson' within 'Module' associated with ID: " + moduleId);
        }
        return convertToDto(findLesson);

    }
    // 3. Create a new lesson.
    public LessonDto createLesson(Long moduleId, LessonDto lessonDto) {
        Module findModule = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException(
                        "Unable to locate 'Module' associated with ID: " + moduleId));

        Lesson newLesson = new Lesson();
        newLesson.setTitle(lessonDto.getTitle());
        newLesson.setDescription(lessonDto.getDescription());
        newLesson.setModule(findModule);
        Lesson savedLesson = lessonRepository.save(newLesson);
        return convertToDto(savedLesson);
    }
    // 4. Update existing lesson.
    public LessonDto updateLesson(Long moduleId, Long lessonId, LessonDto lessonDto) {
        Lesson findLesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new NotFoundException(
                        "Unable to locate 'Lesson' associated with ID: " + lessonId));

        if (!findLesson.getModule().getId().equals(moduleId)) {
            throw new NotFoundException(
                    "Unable to locate 'Lesson' within 'Module' associated with ID: " + moduleId);
        }

        findLesson.setTitle(lessonDto.getTitle());
        findLesson.setDescription(lessonDto.getDescription());
        Lesson savedLesson = lessonRepository.save(findLesson);
        return convertToDto(savedLesson);
    }
    // 5. Delete lesson by its ID.
    public void deleteById(Long moduleId, Long lessonId) {
        Lesson findLesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new NotFoundException(
                        "Unable to locate 'Lesson' associated with ID: " + lessonId));
        if (!findLesson.getModule().getId().equals(moduleId)) {
            throw new NotFoundException(
                    "Unable to locate 'Lesson' within 'Module' associated with ID: " + moduleId);
        }
        lessonRepository.delete(findLesson);
    }
    // 6. ConvertToDto
    private LessonDto convertToDto(Lesson lesson) {
        LessonDto dto = new LessonDto();
        dto.setId(lesson.getId());
        dto.setTitle(lesson.getTitle());
        dto.setDescription(lesson.getDescription());
        dto.setModuleId(lesson.getModule().getId());
        return dto;
    }
}