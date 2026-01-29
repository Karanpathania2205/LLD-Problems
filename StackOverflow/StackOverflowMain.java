package StackOverflow;

public class StackOverflowMain {
    public static void main(String[] args) {

        User alice = new User("U1", "Alice", "alice@mail.com");
        User bob = new User("U2", "Bob", "bob@mail.com");

        QuestionService qs = QuestionService.getInstance();
        qs.registerObserver(new EmailNotificationService());

        Question q1 = new Question("Q1", "What is JVM?", "Explain JVM internals", alice);
        qs.createQuestion(q1);

        Answer a1 = new Answer("A1", bob, "JVM is a virtual machine...");
        qs.addAnswer("Q1", a1);

        AnswerService as = AnswerService.getInstance();
        as.voteAnswer(a1, alice, VoteType.UPVOTE);
        as.acceptAnswer(a1);

        CommentService cs = CommentService.getInstance();
        Comment c1 = cs.createComment("C1", alice, "Good explanation!");
        as.addComment(a1, c1);

        System.out.println("Bob reputation: " + bob.getReputation());
    }
}

