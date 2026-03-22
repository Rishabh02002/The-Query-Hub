package com.github.Rishabh02002.QueryHub.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.github.Rishabh02002.QueryHub.entities.Likes;

@Repository
public interface LikeRepository extends JpaRepository<Likes, Long> {

    // counting the total number of likes on a Answer
    @Query("SELECT COUNT(l) FROM Likes l WHERE l.answer.answerId = :answerId")
    long countLikesByAnswerId(@Param("answerId") Long answerId);

    // checking if user has liked the Answer or not
    boolean existsByAnswer_AnswerIdAndUser_Id(Long answerId, Long userId);

    // fetching like to dalete the like in case of unlike
    Optional<Likes> findByAnswer_AnswerIdAndUser_Id(Long answerId, Long userId);

    
}
