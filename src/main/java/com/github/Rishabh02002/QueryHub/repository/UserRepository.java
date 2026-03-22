package com.github.Rishabh02002.QueryHub.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.github.Rishabh02002.QueryHub.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByIdAndPassword(Long id, String password);

    List<User> findByAdminIdOrderByIdAsc(Long adminId);

    @Query("SELECT u FROM User u WHERE u.isFaculty = true AND u.id != :currentUserId " +
            "AND u.id NOT IN (SELECT f.following.id FROM Follow f WHERE f.follower.id = :currentUserId)")
    List<User> findSuggestedFaculty(@Param("currentUserId") Long currentUserId, Pageable pageable);

    
}
