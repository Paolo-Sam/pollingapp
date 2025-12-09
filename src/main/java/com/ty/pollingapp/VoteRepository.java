// VoteRepository.java
package com.ty.pollingapp;

import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository<Vote, Long> {
    // Custom query to check if a user has already voted on a specific poll
    boolean existsByPollIdAndUserId(Long pollId, Long userId);

 // New method to count votes for a specific option
    long countByPollIdAndSelectedOption(Long pollId, int selectedOption);
}