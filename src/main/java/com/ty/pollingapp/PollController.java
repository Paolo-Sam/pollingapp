package com.ty.pollingapp;

 // You will need to create this DTO class
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/polls")
public class PollController {

    @Autowired
    private PollRepository pollRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private VoteRepository voteRepository;

    // --- ADMIN ACCESS ONLY: Retrieve all polls (often used for data/dashboard) ---
    // Defined in SecurityConfig to require ROLE_ADMIN
    @GetMapping 
    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    // --- PUBLIC/AUTHENTICATED ACCESS: Get Poll Details (without votes) ---
    @GetMapping("/{id}")
    public ResponseEntity<Poll> getPollById(@PathVariable Long id) {
        Optional<Poll> poll = pollRepository.findById(id);
        return poll.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // --- ADMIN ACCESS ONLY: Create a new poll ---
    // Defined in SecurityConfig to require ROLE_ADMIN (or similar)
    @PostMapping
    public Poll createPoll(@RequestBody Poll poll) {
        // NOTE: The previous simple vote counters (votes1, votes2) are removed 
        // from the Poll entity and are now derived from the Vote table.
        return pollRepository.save(poll);
    }

    // --- USER ACCESS ONLY: Record a vote and enforce single-vote rule ---
    // Requires ROLE_USER (or authenticated users) as defined in SecurityConfig
    @PostMapping("/{id}/vote/{option}")
    public ResponseEntity<?> recordVote(
        @PathVariable Long id, 
        @PathVariable int option,
        Authentication authentication // Spring Security injects the currently logged-in user
    ) {
        if (option != 1 && option != 2) {
            return ResponseEntity.badRequest().body("Invalid option specified. Must be 1 or 2.");
        }
        
        // 1. Get the currently logged-in user entity
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
                                  .orElseThrow(() -> new RuntimeException("Authenticated user not found in database."));

        // 2. Enforce the single-vote rule
        if (voteRepository.existsByPollIdAndUserId(id, user.getId())) {
            return ResponseEntity.status(403).body("You have already voted on this poll.");
        }

        // 3. Find the poll and record the vote
        return pollRepository.findById(id).map(poll -> {
            Vote vote = new Vote();
            vote.setPoll(poll);
            vote.setUser(user);
            vote.setSelectedOption(option);
            
            voteRepository.save(vote);
            
            return ResponseEntity.ok("Vote successfully recorded.");
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // --- ADMIN ACCESS ONLY: Get Total Vote Counts (Admin Dashboard) ---
    // Endpoint to calculate and return vote totals, protected by security config
    @GetMapping("/admin/{id}/results")
    public ResponseEntity<PollResultDTO> getPollResults(@PathVariable Long id) {
        Poll poll = pollRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Poll not found"));

        // Use the VoteRepository to calculate vote totals
        long option1Votes = voteRepository.countByPollIdAndSelectedOption(id, 1);
        long option2Votes = voteRepository.countByPollIdAndSelectedOption(id, 2);
        long totalVotes = option1Votes + option2Votes;

        // Populate the DTO (Data Transfer Object)
        PollResultDTO result = new PollResultDTO();
        result.setPollId(poll.getId());
        result.setQuestion(poll.getQuestion());
        result.setOption1Votes(option1Votes);
        result.setOption2Votes(option2Votes);
        result.setTotalVotes(totalVotes);

        return ResponseEntity.ok(result);
    }
}