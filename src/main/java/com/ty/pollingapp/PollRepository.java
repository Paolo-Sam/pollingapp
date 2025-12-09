package com.ty.pollingapp;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PollRepository extends JpaRepository<Poll, Long> {
    // Custom query methods can be added here if needed, 
    // e.g., List<Poll> findByQuestionContaining(String keyword);
}