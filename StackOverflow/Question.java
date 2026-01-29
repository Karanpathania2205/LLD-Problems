package StackOverflow;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;


class Question {
    private final String questionId;
    private final String title;
    private final String description;
    private final User author;

    private final List<String> tags = new CopyOnWriteArrayList<>();
    private final List<Answer> answers = new CopyOnWriteArrayList<>();
    private final List<Comment> comments = new CopyOnWriteArrayList<>();

    public Question(String questionId, String title, String description, User author) {
        this.questionId = questionId;
        this.title = title;
        this.description = description;
        this.author = author;
    }

    public void addAnswer(Answer answer) {
        answers.add(answer);
    }

    public String getQuestionId() {
        return this.questionId;
    }

    public void addComment(Comment comment) {
        comments.add(comment);
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public User getAuthor() {
        return author;
    }
}


