package com.github.Rishabh02002.QueryHub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.github.Rishabh02002.QueryHub.entities.Questions;

@Repository
public interface QuestionRepository extends JpaRepository<Questions, Long> {

}
