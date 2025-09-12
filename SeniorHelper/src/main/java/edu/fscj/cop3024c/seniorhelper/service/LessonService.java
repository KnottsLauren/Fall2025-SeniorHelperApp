package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.repository.LessonRepository;
import edu.fscj.cop3024c.seniorhelper.repository.ModuleRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LessonService {

    @Autowired
    private LessonRepository lessonRepository;
    private ModuleRepository moduleRepository;  //TODO: Assign moduleRepository.

    public List<Lesson> findLessonsByModuleId(Long moduleId) {
        return lessonRepository.findByModule_Id(moduleId);
    }

    public Lesson findById(Long id) {
        return lessonRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(
                        "Unable to locate 'Lesson' associated with ID: " + Long.toString(id)));
    }

    public Lesson create(Long moduleId, Lesson lesson) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException(
                        "Unable to locate 'Module' associated with ID: " + Long.toString(moduleId)));
        lesson.setModule(module);
        return lessonRepository.save(lesson);
    }

    public Lesson save(Lesson lesson) {
        return lessonRepository.save(lesson);
    }

    public void deleteById(Long id) {
        lessonRepository.deleteById(id);
    }
}