package com.github.Rishabh02002.QueryHub.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.github.Rishabh02002.QueryHub.entities.Follow;
import com.github.Rishabh02002.QueryHub.entities.User;
import com.github.Rishabh02002.QueryHub.repository.FollowRepository;
import com.github.Rishabh02002.QueryHub.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class FollowService {
    @Autowired private FollowRepository followRepository;
    @Autowired private UserRepository userRepository;

    @Transactional
    public String toggleFollow(Long followerId, Long followingId) {
        if (followerId.equals(followingId)) return "You cannot follow yourself";

        Optional<Follow> existingFollow = followRepository.findByFollowerIdAndFollowingId(followerId, followingId);

        if (existingFollow.isPresent()) {
            followRepository.delete(existingFollow.get());
            return "Unfollowed successfully";
        } else {
            User follower = userRepository.findById(followerId).orElseThrow();
            User following = userRepository.findById(followingId).orElseThrow();
            
            Follow follow = new Follow();
            follow.setFollower(follower);
            follow.setFollowing(following);
            followRepository.save(follow);
            return "Followed successfully";
        }
    }
    public Boolean doesFollow(Long currentUserId,Long followingId)
    {
        return followRepository.existsByFollowerIdAndFollowingId(currentUserId, followingId);
    }
}
