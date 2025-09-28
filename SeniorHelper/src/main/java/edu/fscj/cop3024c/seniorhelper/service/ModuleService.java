package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.model.LessonDto;
import edu.fscj.cop3024c.seniorhelper.model.ModuleDto;
import edu.fscj.cop3024c.seniorhelper.repository.ModuleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModuleService {

    private final ModuleRepository moduleRepository;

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
    public ModuleDto save(ModuleDto moduleDto) {
        Module createModule = new Module();
        createModule.setTitle(moduleDto.getTitle());
        createModule.setDescription(moduleDto.getDescription());

        if (moduleDto.getLessons() != null) {
            createModule.setLessons(lessonDtoToEntity(moduleDto.getLessons()));
            if (createModule.getLessons() != null) {
                createModule.getLessons().forEach(l -> l.setModule(createModule));
            }
        }

        Module saved = moduleRepository.save(createModule);
        return convertToDto(saved);
    }

    @Transactional
    public ModuleDto update(Long id, ModuleDto moduleDto) {
        Module existing = moduleRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Unable to locate 'Module' associated with ID: " + id));

        if (moduleDto.getTitle() != null) {
            existing.setTitle(moduleDto.getTitle());
        }
        if (moduleDto.getDescription() != null) {
            existing.setDescription(moduleDto.getDescription());
        }
        if (moduleDto.getLessons() != null) {
            existing.setLessons(lessonDtoToEntity(moduleDto.getLessons()));
            if (existing.getLessons() != null) {
                existing.getLessons().forEach(l -> l.setModule(existing));
            }
        }

        Module saved = moduleRepository.save(existing);
        return convertToDto(saved);
    }

    @Transactional
    public ModuleDto delete(Long id) {
        Module toDelete = moduleRepository.findById(id).orElseThrow(() ->
                new NotFoundException("Unable to locate 'Module' associated with ID: " + id));
        ModuleDto deletedDto = convertToDto(toDelete);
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
                })
                .collect(Collectors.toList());
    }
}