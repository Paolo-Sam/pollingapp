package com.ty.pollingapp;

import jakarta.persistence.*;

@Entity
@Table(name = "votes", uniqueConstraints = {
    // Crucial constraint to enforce ONE VOTE PER USER PER POLL
    @UniqueConstraint(columnNames = {"poll_id", "user_id"})
})
public class Vote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "poll_id", nullable = false)
    private Poll poll;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private int selectedOption; // 1 or 2

    // Getters and Setters...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Poll getPoll() { return poll; }
    public void setPoll(Poll poll) { this.poll = poll; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public int getSelectedOption() { return selectedOption; }
    public void setSelectedOption(int selectedOption) { this.selectedOption = selectedOption; }
}