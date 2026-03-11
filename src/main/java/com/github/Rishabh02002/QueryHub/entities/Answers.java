package com.github.Rishabh02002.QueryHub.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Answers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long answerId;
    private String answer;

    // @ManyToOne indicates a many-to-one relationship.
    // Many Answers belong to one Question.
    @ManyToOne
    // @JoinColumn specifies the foreign key column in the 'answers' table
    // that references the primary key of the 'questions' table.
    // The name of the column will be 'question_id' in the database.
    @JoinColumn(name = "question_id")
    private Questions question;

}
