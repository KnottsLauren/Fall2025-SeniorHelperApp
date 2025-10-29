package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Answer;
import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.Quiz;
import edu.fscj.cop3024c.seniorhelper.entities.Question;
import edu.fscj.cop3024c.seniorhelper.error.NotFoundException;
import edu.fscj.cop3024c.seniorhelper.model.AnswerDto;
import edu.fscj.cop3024c.seniorhelper.repository.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;
import java.util.*;

@Service
public class AnswerService {

    @Autowired private AnswerRepository answerRepository;
    @Autowired private ModuleRepository moduleRepository;
//    @Autowired private LessonRepository lessonRepository;
    @Autowired private QuizRepository quizRepository;
    @Autowired private QuestionRepository questionRepository;

    public AnswerService(AnswerRepository answerRepository, ModuleRepository moduleRepository,
                         QuizRepository quizRepository, QuestionRepository questionRepository) {
        this.answerRepository = answerRepository;
        this.moduleRepository = moduleRepository;
        this.quizRepository = quizRepository;
        this.questionRepository = questionRepository;
    }

    @Transactional
    public AnswerDto createAnswer(Long moduleId, Long questionId, AnswerDto dto) {
        Question question = verifyQuestionBelongsToModuleQuiz(moduleId, questionId);

        Answer answer = new Answer();
        answer.setText(dto.getText());
        answer.setCorrect(dto.isCorrect());
        answer.setQuestion(question);
        Answer saved = answerRepository.save(answer);
        return convertToDto(saved);
    }

    @Transactional(readOnly = true)
    public List<AnswerDto> findAnswersByQuestion(Long moduleId, Long questionId) {
        Question question = verifyQuestionBelongsToModuleQuiz(moduleId, questionId);

        return question.getAnswers()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());

    }

    @Transactional
    public AnswerDto updateAnswer(Long moduleId, Long questionId, Long answerId, AnswerDto dto) {
        Answer answer = verifyAnswer(moduleId, questionId, answerId);

        answer.setText(dto.getText());
        answer.setCorrect(dto.isCorrect());
        Answer updated = answerRepository.save(answer);
        return convertToDto(updated);
    }

    @Transactional
    public void deleteAnswer(Long moduleId, Long questionId, Long answerId) {
        Answer answer = verifyAnswer(moduleId, questionId, answerId);
        answerRepository.delete(answer);
    }

    private Question verifyQuestionBelongsToModuleQuiz(Long moduleId, Long questionId) {
        Quiz quiz = quizRepository.findByModuleId(moduleId)
                .orElseThrow(() -> new NotFoundException("Quiz not found in module with ID: " + moduleId));

        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new NotFoundException("Question not found with ID: " + questionId));

        if (!question.getQuiz().getId().equals(quiz.getId())) {
            throw new NotFoundException("Question does not belong to this module's quiz.");
        }
        return question;
    }

    private Answer verifyAnswer(Long moduleId, Long questionId, Long answerId) {
        Question question = verifyQuestionBelongsToModuleQuiz(moduleId, questionId);

        Answer answer = answerRepository.findById(answerId)
                .orElseThrow(() -> new NotFoundException("Answer not found with ID: " + answerId));

        if (!answer.getQuestion().getId().equals(questionId)) {
            throw new NotFoundException("Answer does not belong to this question.");
        }
        return answer;
    }

    public AnswerDto convertToDto(Answer answer) {
        AnswerDto dto = new AnswerDto();
        dto.setId(answer.getId());
        dto.setText(answer.getText());
        dto.setCorrect(answer.isCorrect());
        return dto;
    }


    // 1. Create a new answer.
//    @Transactional
//    public AnswerDto createAnswer(Long moduleId, Long lessonId, Long quizId, Long questionId, AnswerDto dto) {
//        verify(moduleId, lessonId, quizId, questionId);
//        Question question = questionRepository.findById(questionId)
//                .orElseThrow(() -> new NotFoundException("Question not found with ID: " + questionId));
//
//        Answer answer = new Answer();
//        answer.setText(dto.getText());
//        answer.setCorrect(dto.isCorrect());
//        answer.setQuestion(question);
//        Answer saved = answerRepository.save(answer);
//        return convertToDto(saved);
//    }
//    // 2. Get all answers.
//    @Transactional(readOnly = true)
//    public List<AnswerDto> getAllAnswers(Long moduleId, Long lessonId, Long quizId, Long questionId) {
//        verify(moduleId, lessonId, quizId, questionId);
//        return answerRepository.findAllByQuestionId(questionId)
//                .stream()
//                .map(this::convertToDto)
//                .collect(Collectors.toList()); // Works in Java 8+ vs .toList();
//    }
//    // 3. Get one answer.
//    @Transactional(readOnly = true)
//    public AnswerDto getAnswer(Long moduleId, Long lessonId, Long quizId, Long questionId, Long answerId) {
//        verify(moduleId, lessonId, quizId, questionId);
//        Answer answer = answerRepository.findById(answerId)
//                .orElseThrow(() -> new NotFoundException("Answer not found with ID: " + answerId));
//
//        if (!answer.getQuestion().getId().equals(questionId)) {
//            throw new NotFoundException("Answer does not belong to this question");
//        }
//        return convertToDto(answer);
//    }
//    // 4. Update an answer.
//    @Transactional
//    public AnswerDto updateAnswer(Long moduleId, Long lessonId, Long quizId, Long questionId, Long answerId, AnswerDto dto) {
//        verify(moduleId, lessonId, quizId, questionId);
//        Answer answer = answerRepository.findById(answerId)
//                .orElseThrow(() -> new NotFoundException("Answer not found with ID: " + answerId));
//
//        if (!answer.getQuestion().getId().equals(questionId)) {
//            throw new NotFoundException("Answer does not belong to this question");
//        }
//        answer.setText(dto.getText());
//        answer.setCorrect(dto.isCorrect());
//        Answer saved = answerRepository.save(answer);
//        return convertToDto(saved);
//    }
//    // 5. Delete an answer.
//    @Transactional
//    public void deleteAnswer(Long moduleId, Long lessonId, Long quizId, Long questionId, Long answerId) {
//        verify(moduleId, lessonId, quizId, questionId);
//        Answer answer = answerRepository.findByIdAndQuestionId(answerId, questionId)
//                        .orElseThrow(() -> new NotFoundException(
//                                "Answer not found with ID: " + answerId));
//        Question question = answer.getQuestion();
//        question.getAnswers().remove(answer);
//        answerRepository.delete(answer);
//    }
//    // Helper methods.
//    private void verify(Long moduleId, Long lessonId, Long quizId, Long questionId) {
//        Module module = moduleRepository.findById(moduleId)
//                .orElseThrow(() -> new NotFoundException("Module not found with ID: " + moduleId));
//        Lesson lesson = lessonRepository.findById(lessonId)
//                .orElseThrow(() -> new NotFoundException("Lesson not found with ID: " + lessonId));
//        Quiz quiz = quizRepository.findById(quizId)
//                .orElseThrow(() -> new NotFoundException("Quiz not found with ID: " + quizId));
//        Question question = questionRepository.findById(questionId)
//                .orElseThrow(() -> new NotFoundException("Question not found with ID: " + questionId));
//
//        if (!lesson.getModule().getId().equals(module.getId())) {
//            throw new NotFoundException("Lesson does not belong to module");
//        }
//        if (!quiz.getLesson().getId().equals(lesson.getId())) {
//            throw new NotFoundException("Quiz does not belong to lesson");
//        }
//        if (!question.getQuiz().getId().equals(quiz.getId())) {
//            throw new NotFoundException("Question does not belong to quiz");
//        }
//    }

}