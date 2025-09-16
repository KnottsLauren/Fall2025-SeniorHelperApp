package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.model.LessonDto;
import edu.fscj.cop3024c.seniorhelper.model.ModuleDto;
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.repository.ModuleRepository;
import org.springframework.transaction.annotation.Transactional;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModuleService {

    //@Autowired
    private ModuleRepository moduleRepository;

    public ModuleService(ModuleRepository moduleRepository) {
        this.moduleRepository = moduleRepository;
    }

   @Transactional(readOnly = true)
   public List<ModuleDto> findAll() {
        return moduleRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ModuleDto findById(Long id) {
        return moduleRepository.findById(id)
                .map(this::convertToDto)
                .orElseThrow(() ->
                        new NotFoundException("Unable to locate 'Module' associated with ID: " + id));
    }

    @Transactional
    public ModuleDto update(Long id, ModuleDto moduleDto) {
        Module existing = moduleRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Unable to locate 'Module' associated with ID: " + id));

        // 🔽 Only update fields that are present (non-null) in the request
        if (moduleDto.getTitle() != null) {
            existing.setTitle(moduleDto.getTitle());
        }
        if (moduleDto.getDescription() != null) {
            existing.setDescription(moduleDto.getDescription());
        }
        // If you allow updating lessons via this endpoint, guard similarly:
        if (moduleDto.getLessons() != null) {
            existing.setLessons(lessonDtoToEntity(moduleDto.getLessons()));
        }

        Module saved = moduleRepository.save(existing);
        return convertToDto(saved);
    }

    @Transactional
    public ModuleDto save(ModuleDto moduleDto) {
        Module createModule = new Module();
        createModule.setTitle(moduleDto.getTitle());
        createModule.setDescription(moduleDto.getDescription());

        if (moduleDto.getLessons() != null) {
            createModule.setLessons(lessonDtoToEntity(moduleDto.getLessons()));
        }
        Module savedModule = moduleRepository.save(createModule);
        return convertToDto(savedModule);
    }

    @Transactional
    public ModuleDto delete(Long id) {
        Module toBeDeleted = moduleRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Unable to locate 'Module' associated with ID: " + id));
        ModuleDto deletedDto = convertToDto(toBeDeleted);
        moduleRepository.deleteById(id);
        return deletedDto;
    }

    private ModuleDto convertToDto(Module module) {
        ModuleDto dto = new ModuleDto();
        dto.setId(module.getId());
        dto.setTitle(module.getTitle());
        dto.setDescription(module.getDescription());

        if (module.getLessons() != null) {
            final Long parentId = module.getId();
            dto.setLessons(
                    module.getLessons().stream()
                            .map(lesson -> toLessonDto(lesson, parentId))
                            .collect(Collectors.toList())
            );
        }
        return dto;
    }

    // Map a Lesson entity to a LessonDto without touching lesson.getModule() (avoids lazy loads)
    private LessonDto toLessonDto(Lesson lesson, Long parentModuleId) {
        LessonDto dto = new LessonDto();
        dto.setId(lesson.getId());
        dto.setTitle(lesson.getTitle());
        dto.setDescription(lesson.getDescription());
        dto.setModuleId(parentModuleId);
        return dto;
    }

    private List<Lesson> lessonDtoToEntity(List<LessonDto> lessonDtos) {
        return lessonDtos.stream()
                .map(lessonDto -> {
                    Lesson lesson = new Lesson();
                    lesson.setId(lessonDto.getId());
                    lesson.setTitle(lessonDto.getTitle());
                    lesson.setDescription(lessonDto.getDescription());
                    return lesson;
                }).collect(Collectors.toList());
    }

//    private List<LessonDto> lessonEntityToDto(List<Lesson> lessons) {
//        return lessons.stream()
//                .map(lesson -> {
//                    LessonDto lessonDto = new LessonDto();
//                    lessonDto.setId(lesson.getId());
//                    lessonDto.setTitle(lesson.getTitle());
//                    lessonDto.setDescription(lesson.getDescription());
//                    return lessonDto;
//                }).collect(Collectors.toList());
//    }
}