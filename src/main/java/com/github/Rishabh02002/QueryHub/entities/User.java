package com.github.Rishabh02002.QueryHub.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class User {
    @Id
    @Column(columnDefinition = "BIGINT")
    private long id;
    @Column(name = "password", nullable = false)
    private String password;
    @Column(name = "isfaculty", nullable = false)
    private boolean isFaculty;

}
