package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Quiz;
import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.model.QuizDto;
import edu.fscj.cop3024c.seniorhelper.repository.ModuleRepository;
//import edu.fscj.cop3024c.seniorhelper.service.QuestionService;
import edu.fscj.cop3024c.seniorhelper.repository.QuizRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;
import edu.fscj.cop3024c.seniorhelper.entities.User;

@Service
public class QuizService {

    private final ProgressService progressService;
    @Autowired private QuizRepository quizRepository;
    @Autowired private ModuleRepository moduleRepository;
//    @Autowired private LessonRepository lessonRepository;
    @Autowired private QuestionService questionService;

    public QuizService(QuizRepository quizRepository, ModuleRepository moduleRepository,
                       QuestionService questionService, ProgressService progressService) {
        this.quizRepository = quizRepository;
        this.moduleRepository = moduleRepository;
        this.questionService = questionService;
        this.progressService = progressService;
    }

    // Create a new quiz for a module.
    @Transactional
    public QuizDto createQuiz(Long moduleId, QuizDto quizDto) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Module not found with ID: " + moduleId));

        // Check if module already has a quiz, if it does - stop before an invalid state occurs.
        if (module.getQuiz() != null) {
            throw new IllegalStateException("Module already has a quiz assigned.");
        }

        Quiz quiz = new Quiz();
        quiz.setName(quizDto.getName());
        quiz.setModule(module);

        Quiz saved = quizRepository.save(quiz);
        module.setQuiz(saved);
        moduleRepository.save(module);
        return convertToDto(saved);
    }

    @Transactional(readOnly = true)
    public QuizDto findQuiz(Long moduleId) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Module not found with ID: " + moduleId));

        Quiz quiz = module.getQuiz();
        if (quiz == null) {
            throw new NotFoundException("Quiz not found for module ID: " + moduleId);
        }
        return convertToDto(quiz);
    }

    @Transactional
    public QuizDto updateQuiz(Long moduleId, QuizDto quizDto) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Module not found with ID: " + moduleId));

        Quiz quiz = module.getQuiz();
        if (quiz == null) {
            throw new NotFoundException("Quiz not found for module ID: " + moduleId);
        }

        quiz.setName(quizDto.getName());
        Quiz updated = quizRepository.save(quiz);
        return convertToDto(updated);
    }

    @Transactional
    public void deleteQuiz(Long moduleId) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Module not found with ID: " + moduleId));

        Quiz quiz = module.getQuiz();
        if (quiz != null) {
            module.setQuiz(null);
            moduleRepository.save(module);
            quizRepository.delete(quiz);
        }
    }

    public QuizDto convertToDto(Quiz quiz) {
        QuizDto dto = new QuizDto();
        dto.setId(quiz.getId());
        dto.setName(quiz.getName());
        dto.setQuestions(
                quiz.getQuestions()
                        .stream()
                        .map(questionService::convertToDto)
                        .collect(Collectors.toList())
        );
        return dto;
    }

//    public QuizService(QuizRepository quizRepository, ModuleRepository moduleRepository,
//                       LessonRepository lessonRepository, QuestionService questionService, ProgressService progressService) {
//        this.quizRepository = quizRepository;
//        this.moduleRepository = moduleRepository;
//        this.lessonRepository = lessonRepository;
//        this.questionService = questionService;
//        this.progressService = progressService;
//    }
    // 1. Create a new quiz.
//    @Transactional
//    public QuizDto createQuiz(Long moduleId, Long lessonId, QuizDto quizDto) {
//        verifyModuleAndLesson(moduleId, lessonId);
//        Lesson lesson = lessonRepository.findById(lessonId)
//                .orElseThrow(() -> new NotFoundException("Lesson not found"));
//
//        Quiz quiz = new Quiz();
//        quiz.setName(quizDto.getName());
//        quiz.setLesson(lesson);
//        quiz = quizRepository.save(quiz);
//        return convertToDto(quiz);
//    }
//    // 2. Retrieve one quiz.
//    @Transactional(readOnly = true)
//    public QuizDto findQuiz(Long moduleId, Long lessonId, Long quizId) {
//        verifyModuleAndLesson(moduleId, lessonId);
//        Quiz quiz = quizRepository.findByIdAndLessonId(quizId, lessonId)
//                .orElseThrow(() -> new NotFoundException(
//                        "Quiz not found with ID: " + quizId));
//        return convertToDto(quiz);
//    }
//    // 3. Retrieve all quizzes.
//    @Transactional(readOnly = true)
//    public List<QuizDto> findAllQuizzes(Long moduleId, Long lessonId) {
//        verifyModuleAndLesson(moduleId, lessonId);
//        return quizRepository.findByLessonId(lessonId)
//                .stream()
//                .map(this::convertToDto)
//                .collect(Collectors.toList());
//    }
//    // 4. Update quiz.
//    @Transactional
//    public QuizDto updateQuiz(Long moduleId, Long lessonId, Long quizId, QuizDto quizDto) {
//        verifyModuleAndLesson(moduleId, lessonId);
//        Quiz quiz = quizRepository.findByIdAndLessonId(quizId, lessonId)
//                .orElseThrow(() -> new NotFoundException(
//                        "Quiz not found with ID: " + quizId));
//        quiz.setName(quizDto.getName());
//        quiz = quizRepository.save(quiz);
//        return convertToDto(quiz);
//    }
//    // 5. Delete quiz.
//    @Transactional
//    public void deleteQuiz(Long moduleId, Long lessonId, Long quizId) {
//        verifyModuleAndLesson(moduleId, lessonId);
//        Quiz quiz = quizRepository.findByIdAndLessonId(quizId, lessonId)
//                .orElseThrow(() -> new NotFoundException(
//                        "Quiz not found with ID: " + quizId));
//        Lesson lesson = quiz.getLesson();
//        lesson.getQuizzes().remove(quiz);
//        quizRepository.delete(quiz);
//    }
//    // 6. Verify that a lesson belongs to a module.
//    private void verifyModuleAndLesson(Long moduleId, Long lessonId) {
//        Module module = moduleRepository.findById(moduleId)
//                .orElseThrow(() -> new NotFoundException(
//                        "Module not found with ID: " + moduleId));
//        Lesson lesson = lessonRepository.findById(lessonId)
//                .orElseThrow(() -> new NotFoundException(
//                        "Lesson not found with ID: " + lessonId));
//
//        if(!lesson.getModule().getId().equals(module.getId())) {
//            throw new NotFoundException("Lesson does not belong to the module.");
//        }
//    }
//    // 7. ConvertToDto.
//    public QuizDto convertToDto(Quiz quiz) {
//        QuizDto dto = new QuizDto();
//        dto.setId(quiz.getId());
//        dto.setName(quiz.getName());
//        dto.setQuestions(
//                quiz.getQuestions()
//                        .stream()
//                        .map(questionService::convertToDto)
//                        .collect(Collectors.toList())
//        );
//        return dto;
//    }



    // 8. Complete Quiz.
//    @Transactional
//    public void completeQuiz(Long moduleId, Long lessonId, Long quizId, User user) {
//        verifyModuleAndLesson(moduleId, lessonId);
//
//        // Ensure the quiz belongs to the lesson
//        Quiz quiz = quizRepository.findByIdAndLessonId(quizId, lessonId)
//                .orElseThrow(() -> new NotFoundException("Quiz not found with ID: " + quizId));
//
//        // Mark the lesson complete using existing ProgressService logic
//        progressService.complete(moduleId, lessonId, user);
//    }
}
