package com.github.Rishabh02002.QueryHub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.github.Rishabh02002.QueryHub.entities.Answers;

@Repository
public interface AnswerRepository extends JpaRepository<Answers, Long> {
    @Query("FROM Answers a WHERE a.question.questionId = :questionId ORDER BY a.answerId ASC")
    public List<Answers> findAnswersByQuestionId(@Param("questionId") Long questionId);

    @Query("SELECT COUNT(l) FROM Answers a JOIN a.likes l WHERE a.user.id = :userId")
    Long countTotalLikesByUserId(@Param("userId") Long userId);

    List<Answers> findByUserId(Long userId);
}
