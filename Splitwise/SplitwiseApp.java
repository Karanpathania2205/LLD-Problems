package Splitwise;

import java.math.BigDecimal;
import java.util.List;

public class SplitwiseApp {

    public static void main(String[] args) {

        // Users
        User alice = new User("Alice", "alice@gmail.com");
        User bob = new User("Bob", "bob@gmail.com");
        User charlie = new User("Charlie", "charlie@gmail.com");

        // Group
        Group tripGroup = new Group("Goa Trip");
        tripGroup.addMember(alice);
        tripGroup.addMember(bob);
        tripGroup.addMember(charlie);

        // Balance Sheet
        BalanceSheet balanceSheet = new BalanceSheet();

        // Expense Service
        ExpenseService expenseService = new ExpenseService(balanceSheet);

        // Participants
        List<User> participants = List.of(alice, bob, charlie);

        // Split Strategy
        SplitStrategy equalSplit = new EqualSplitStrategy();

        // Add Expense
        expenseService.addExpense(
                tripGroup,
                alice,                          // paid by Alice
                new BigDecimal("300"),          // amount
                "Lunch",
                participants,
                equalSplit,
                null
        );

        // Check balances
        System.out.println("Bob owes: " + balanceSheet.getBalance(bob));
        System.out.println("Charlie owes: " + balanceSheet.getBalance(charlie));
        System.out.println("Alice gets back: " + balanceSheet.getBalance(alice));
    }
}

