package StackOverflow;

import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

class Answer {
    private final String answerId;
    private final User author;
    private final String content;
    private volatile AnswerStatus status = AnswerStatus.NOT_ACCEPTED;

    private final Set<String> upvoters = ConcurrentHashMap.newKeySet();
    private final Set<String> downvoters = ConcurrentHashMap.newKeySet();
    private final List<Comment> comments = new CopyOnWriteArrayList<>();

    public Answer(String answerId, User author, String content) {
        this.answerId = answerId;
        this.author = author;
        this.content = content;
    }

    public synchronized void vote(User voter, VoteType voteType) {
        if (voteType == VoteType.UPVOTE && upvoters.add(voter.getUserId())) {
            downvoters.remove(voter.getUserId());
            author.updateReputation(10);
        } else if (voteType == VoteType.DOWNVOTE && downvoters.add(voter.getUserId())) {
            upvoters.remove(voter.getUserId());
            author.updateReputation(-2);
        }
    }

    public synchronized void accept() {
        if (status != AnswerStatus.ACCEPTED) {
            status = AnswerStatus.ACCEPTED;
            author.updateReputation(15);
        }
    }

    public void addComment(Comment comment) {
        comments.add(comment);
    }
}


