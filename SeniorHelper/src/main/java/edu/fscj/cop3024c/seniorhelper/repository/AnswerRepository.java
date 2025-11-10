package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.Answer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findAllByQuestionId(Long questionId);
    Optional<Answer> findByIdAndQuestionId(Long quizId, Long questionId);

    @Modifying
    @Query("delete from Answer a where a.id = :answerId and a.question.id = :questionId")
    void deleteByIdAndQuestionId(@Param("answerId") Long answerId, @Param("questionId") Long questionId);
}