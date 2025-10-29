package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.Question;
import edu.fscj.cop3024c.seniorhelper.entities.Quiz;
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.model.QuestionDto;
import edu.fscj.cop3024c.seniorhelper.repository.LessonRepository;
import edu.fscj.cop3024c.seniorhelper.repository.ModuleRepository;
import edu.fscj.cop3024c.seniorhelper.repository.QuizRepository;
import edu.fscj.cop3024c.seniorhelper.repository.QuestionRepository;
// import edu.fscj.cop3024c.seniorhelper.service.AnswerService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class QuestionService {

    @Autowired private ModuleRepository moduleRepository;
//    @Autowired private LessonRepository lessonRepository;
    @Autowired private QuizRepository quizRepository;
    @Autowired private QuestionRepository questionRepository;
    @Autowired private AnswerService answerService;

    public QuestionService(ModuleRepository moduleRepository, QuizRepository quizRepository,
                           QuestionRepository questionRepository, AnswerService answerService) {
        this.moduleRepository = moduleRepository;
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
        this.answerService = answerService;
    }

    @Transactional
    public QuestionDto createQuestion(Long moduleId, QuestionDto dto) {
        Quiz quiz = verifyModuleQuiz(moduleId);

        Question question = new Question();
        question.setText(dto.getText());
        question.setQuiz(quiz);
        Question saved = questionRepository.save(question);
        return convertToDto(saved);
    }

    @Transactional(readOnly = true)
    public List<QuestionDto> findAllQuestions(Long moduleId) {
        Quiz quiz = verifyModuleQuiz(moduleId);
        return questionRepository.findByQuizId(quiz.getId())
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public QuestionDto updateQuestion(Long moduleId, Long questionId, QuestionDto dto) {
        Quiz quiz = verifyModuleQuiz(moduleId);
        Question question = questionRepository.findByIdAndQuizId(questionId, quiz.getId())
                .orElseThrow(() -> new NotFoundException("Question not found"));

        question.setText(dto.getText());
        Question updated = questionRepository.save(question);
        return convertToDto(updated);
    }

    @Transactional
    public void deleteQuestion(Long moduleId, Long questionId) {
        Quiz quiz = verifyModuleQuiz(moduleId);
        Question question = questionRepository.findByIdAndQuizId(questionId, quiz.getId())
                .orElseThrow(() -> new NotFoundException("Question not found"));

        questionRepository.delete(question);
    }

    private Quiz verifyModuleQuiz(Long moduleId) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new NotFoundException("Module not found"));

        return quizRepository.findByModuleId(module.getId())
                .orElseThrow(() -> new NotFoundException("Quiz not found for module"));
    }

    public QuestionDto convertToDto(Question question) {
        QuestionDto dto = new QuestionDto();
        dto.setId(question.getId());
        dto.setText(question.getText());
        dto.setAnswers(
                question.getAnswers()
                        .stream()
                        .map(answerService::convertToDto)
                        .collect(Collectors.toList())
        );
        return dto;
    }

    // 1. Create a new question.
//    @Transactional
//    public QuestionDto createQuestion(Long moduleId, Long lessonId,
//                                      Long quizId, QuestionDto questionDto) {
//        verifyModuleLessonQuiz(moduleId, lessonId, quizId);
//        Quiz quiz = quizRepository.findById(quizId)
//                .orElseThrow(() -> new NotFoundException("Quiz not found"));
//
//        Question question = new Question();
//        question.setText(questionDto.getText());
//        question.setQuiz(quiz);
//        question = questionRepository.save(question);
//        return convertToDto(question);
//    }
//    // 2. Retrieve all questions.
//    @Transactional(readOnly = true)
//    public List<QuestionDto> findAllQuestions(Long moduleId, Long lessonId, Long quizId) {
//        verifyModuleLessonQuiz(moduleId, lessonId, quizId);
//        List<Question> questions = questionRepository.findByQuizId(quizId);
//        return questions.stream()
//                .map(this::convertToDto)
//                .collect(Collectors.toList());
//    }
//    // 3. Update a question.
//    @Transactional
//    public QuestionDto updateQuestion(Long moduleId, Long lessonId, Long quizId,
//                                      Long questionId, QuestionDto questionDto) {
//        Question question = verifyQuestionExists(moduleId, lessonId, quizId, questionId);
//        question.setText(questionDto.getText());
//        question = questionRepository.save(question);
//        return convertToDto(question);
//    }
//    // 4. Delete a question.
//    @Transactional
//    public void deleteQuestion(Long moduleId, Long lessonId, Long quizId, Long questionId) {
//        verifyModuleLessonQuiz(moduleId, lessonId, quizId);
//        Question question = questionRepository.findByIdAndQuizId(questionId, quizId)
//                .orElseThrow(() -> new NotFoundException(
//                        "Question not found with ID: " + questionId));
//        Quiz quiz = question.getQuiz();
//        quiz.getQuestions().remove(question);
//        questionRepository.delete(question);
//    }
//    // Helper methods.
//    private void verifyModuleLessonQuiz(Long moduleId, Long lessonId, Long quizId) {
//        Module module = moduleRepository.findById(moduleId)
//                .orElseThrow(() -> new NotFoundException(
//                        "Module not found with ID: " + moduleId));
//        Lesson lesson = lessonRepository.findById(lessonId)
//                .orElseThrow(() -> new NotFoundException(
//                        "Lesson not found with ID: " + lessonId));
//        Quiz quiz = quizRepository.findById(quizId)
//                .orElseThrow(() -> new NotFoundException(
//                        "Quiz not found with ID: " + quizId));
//
//        if(!lesson.getModule().getId().equals(module.getId())) {
//            throw new NotFoundException("Lesson does not belong to the module;");
//        }
//        if(!quiz.getLesson().getId().equals(lesson.getId())) {
//            throw new NotFoundException("Quiz does not belong to the lesson.");
//        }
//    }
//    private Question verifyQuestionExists(Long moduleId, Long lessonId, Long quizId, Long questionId) {
//        verifyModuleLessonQuiz(moduleId, lessonId, quizId);
//        Question question = questionRepository.findById(questionId)
//                .orElseThrow(() -> new NotFoundException("Question not found with ID: " + questionId));
//
//        if(!question.getQuiz().getId().equals(quizId)) {
//            throw new NotFoundException("Question does not belong to the quiz.");
//        }
//        return question;
//    }

}