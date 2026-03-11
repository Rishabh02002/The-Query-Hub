package com.github.Rishabh02002.QueryHub.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Questions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long questionId;
    private String question;

    // @OneToMany indicates a one-to-many relationship.
    // 'mappedBy = "question"' means the 'question' field in the Answers class
    // is the foreign key that maps this relationship.
    @OneToMany(mappedBy = "question" , cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Answers> answers;

}
