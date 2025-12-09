package com.ty.pollingapp;

public class PollResultDTO {
    private Long pollId;
    private String question;
    private long totalVotes;
    private long option1Votes;
    private long option2Votes;

    // Getters and Setters...
    public Long getPollId() { return pollId; }
    public void setPollId(Long pollId) { this.pollId = pollId; }
    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }
    public long getTotalVotes() { return totalVotes; }
    public void setTotalVotes(long totalVotes) { this.totalVotes = totalVotes; }
    public long getOption1Votes() { return option1Votes; }
    public void setOption1Votes(long option1Votes) { this.option1Votes = option1Votes; }
    public long getOption2Votes() { return option2Votes; }
    public void setOption2Votes(long option2Votes) { this.option2Votes = option2Votes; }
}