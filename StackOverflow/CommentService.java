package StackOverflow;

class CommentService {
    private static final CommentService INSTANCE = new CommentService();

    private CommentService() {}

    public static CommentService getInstance() {
        return INSTANCE;
    }

    public Comment createComment(String id, User user, String content) {
        return new Comment(id, user, content);
    }
}

