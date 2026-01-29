package StackOverflow;

class AnswerService {
    private static final AnswerService INSTANCE = new AnswerService();

    private AnswerService() {}

    public static AnswerService getInstance() {
        return INSTANCE;
    }

    public void voteAnswer(Answer answer, User voter, VoteType voteType) {
        answer.vote(voter, voteType);
    }

    public void acceptAnswer(Answer answer) {
        answer.accept();
    }

    public void addComment(Answer answer, Comment comment) {
        answer.addComment(comment);
    }
}

