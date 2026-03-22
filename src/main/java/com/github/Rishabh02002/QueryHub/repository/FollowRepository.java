package com.github.Rishabh02002.QueryHub.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.github.Rishabh02002.QueryHub.Model.UserResponseDto;
import com.github.Rishabh02002.QueryHub.entities.Follow;

@Repository
public interface FollowRepository extends JpaRepository<Follow, Long> {

    // Check if A follows B
    boolean existsByFollowerIdAndFollowingId(Long followerId, Long followingId);

    // Find the record to delete it (Unfollow)
    Optional<Follow> findByFollowerIdAndFollowingId(Long followerId, Long followingId);

    // Count how many people follow this user
    long countByFollowingId(Long followingId);

    long countByFollowerId(Long userId);

    List<Follow> findByFollowerId(Long userId);

    // @Query("SELECT f.following FROM Follow f WHERE f.follower.id = :userId")
    // List<User> findFollowedUsersByUserId(@Param("userId") Long userId);

    // to know how many follower a user has
    @Query("SELECT new com.github.Rishabh02002.QueryHub.Model.UserResponseDto(" +
            "u.id, u.name, u.isFaculty, " +
            "(SELECT COUNT(f1) FROM Follow f1 WHERE f1.following.id = u.id), " +
            "(SELECT COUNT(f2) FROM Follow f2 WHERE f2.follower.id = u.id), " +
            "u.isFirstLogin) " +
            "FROM Follow f JOIN f.follower u WHERE f.following.id = :userId")
    List<UserResponseDto> findFollowerUserDtosByUserId(@Param("userId") Long userId);

    // find how many people are followed by user
    @Query("SELECT new com.github.Rishabh02002.QueryHub.Model.UserResponseDto(" +
            "u.id, u.name, u.isFaculty, " +
            "(SELECT COUNT(f1) FROM Follow f1 WHERE f1.following.id = u.id), " +
            "(SELECT COUNT(f2) FROM Follow f2 WHERE f2.follower.id = u.id), " +
            "u.isFirstLogin) " +
            "FROM Follow f JOIN f.following u WHERE f.follower.id = :userId")
    List<UserResponseDto> findFollowedUserDtosByUserId(@Param("userId") Long userId);
}