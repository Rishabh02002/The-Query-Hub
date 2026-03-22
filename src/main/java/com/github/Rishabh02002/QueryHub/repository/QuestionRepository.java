package com.github.Rishabh02002.QueryHub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.github.Rishabh02002.QueryHub.entities.Questions;

@Repository
public interface QuestionRepository extends JpaRepository<Questions, Long> {
    List<Questions> findByUserId(Long userId);

    List<Questions> findAllByOrderByCreatedAtDesc();

    @Query("SELECT q FROM Questions q WHERE q.user.admin.instituteId = :instituteId")
    List<Questions> findByAuthorInstitute(@Param("instituteId") String instituteId);
}
