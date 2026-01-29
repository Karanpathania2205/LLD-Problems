package StackOverflow;

import java.time.LocalDateTime;

class Comment {
    private final String commentId;
    private final User author;
    private final String content;
    private final LocalDateTime createdAt;

    public Comment(String commentId, User author, String content) {
        this.commentId = commentId;
        this.author = author;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }
}


