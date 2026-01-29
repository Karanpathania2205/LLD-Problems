package Splitwise;

import java.util.*;

class Group {
    private final String groupId;
    private final String name;
    private final Set<User> members = new HashSet<>();
    private final List<Expense> expenses = new ArrayList<>();

    public Group(String name) {
        this.groupId = UUID.randomUUID().toString();
        this.name = name;
    }

    public void addMember(User user) {
        members.add(user);
    }

    public Set<User> getMembers() {
        return members;
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }
}

