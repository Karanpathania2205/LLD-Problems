package Splitwise;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

class ExpenseService {

    private final BalanceSheet balanceSheet;

    public ExpenseService(BalanceSheet balanceSheet) {
        this.balanceSheet = balanceSheet;
    }

    public synchronized Expense addExpense(
            Group group,
            User paidBy,
            BigDecimal amount,
            String description,
            List<User> participants,
            SplitStrategy strategy,
            Map<User, BigDecimal> meta
    ) {
        Map<User, BigDecimal> splits =
                strategy.split(amount, participants, meta);

        Expense expense = new Expense(paidBy, amount, description, splits);
        group.addExpense(expense);

        for (Map.Entry<User, BigDecimal> entry : splits.entrySet()) {
            User user = entry.getKey();
            BigDecimal share = entry.getValue();

            if (!user.equals(paidBy)) {
                balanceSheet.updateBalance(user, share);
                balanceSheet.updateBalance(paidBy, share.negate());
            }
        }
        return expense;
    }
}

