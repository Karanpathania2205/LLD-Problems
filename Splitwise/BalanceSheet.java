package Splitwise;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

class BalanceSheet {
    private final Map<User, BigDecimal> balances = new HashMap<>();

    public synchronized void updateBalance(User user, BigDecimal amount) {
        balances.put(user, balances.getOrDefault(user, BigDecimal.ZERO).add(amount));
    }

    public BigDecimal getBalance(User user) {
        return balances.getOrDefault(user, BigDecimal.ZERO);
    }
}

