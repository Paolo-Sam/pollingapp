package com.ty.pollingapp;

import jakarta.persistence.*;

@Entity
@Table(name = "polls")
public class Poll {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String question;
    
    // In a real app, you'd have a separate Option entity
    // and a one-to-many relationship, but this is a simplified example.
    private String option1;
    private String option2;
    private int votes1;
    private int votes2;

    // Getters and Setters (omitted for brevity, but required)
    // You can use the 'lombok' dependency to auto-generate these.

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }
    public String getOption1() { return option1; }
    public void setOption1(String option1) { this.option1 = option1; }
    public String getOption2() { return option2; }
    public void setOption2(String option2) { this.option2 = option2; }
    public int getVotes1() { return votes1; }
    public void setVotes1(int votes1) { this.votes1 = votes1; }
    public int getVotes2() { return votes2; }
    public void setVotes2(int votes2) { this.votes2 = votes2; }
}