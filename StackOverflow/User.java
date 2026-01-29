package StackOverflow;

import java.util.concurrent.atomic.AtomicLong;

import java.util.concurrent.atomic.AtomicLong;

class User {
    private final String userId;
    private String name;
    private String email;
    private AtomicLong reputation = new AtomicLong(0);

    public User(String userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }

    public void updateReputation(long delta) {
        reputation.addAndGet(delta);
    }

    public long getReputation() {
        return reputation.get();
    }

    public String getUserId() {
        return userId;
    }
}



