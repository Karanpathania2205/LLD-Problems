package StackOverflow;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

class QuestionService {
    private static final QuestionService INSTANCE = new QuestionService();
    private final Map<String, Question> questions = new ConcurrentHashMap<>();
    private final List<NotificationService> observers = new CopyOnWriteArrayList<>();

    private QuestionService() {}

    public static QuestionService getInstance() {
        return INSTANCE;
    }

    public void registerObserver(NotificationService observer) {
        observers.add(observer);
    }

    public void createQuestion(Question question) {
        questions.put(question.getQuestionId(), question);
    }

    public void addAnswer(String questionId, Answer answer) {
        Question q = questions.get(questionId);
        q.addAnswer(answer);
        notifyObservers(q.getAuthor(), "New answer added to your question");
    }

    public void addCommentToQuestion(String questionId, Comment comment) {
        Question q = questions.get(questionId);
        q.addComment(comment);
        notifyObservers(q.getAuthor(), "New comment on your question");
    }

    private void notifyObservers(User user, String msg) {
        observers.forEach(o -> o.notify(user, msg));
    }
}
