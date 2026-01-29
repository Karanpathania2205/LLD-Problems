package Splitwise;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

class Expense {
    private final String expenseId;
    private final User paidBy;
    private final BigDecimal amount;
    private final String description;
    private final Map<User, BigDecimal> splits;

    public Expense(
            User paidBy,
            BigDecimal amount,
            String description,
            Map<User, BigDecimal> splits
    ) {
        this.expenseId = UUID.randomUUID().toString();
        this.paidBy = paidBy;
        this.amount = amount;
        this.description = description;
        this.splits = splits;
    }

    public Map<User, BigDecimal> getSplits() {
        return splits;
    }

    public User getPaidBy() {
        return paidBy;
    }
}

