package Splitwise;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class PercentageSplitStrategy implements SplitStrategy {
    public Map<User, BigDecimal> split(
            BigDecimal amount,
            List<User> users,
            Map<User, BigDecimal> percentages
    ) {
        Map<User, BigDecimal> result = new HashMap<>();
        for (User u : users) {
            BigDecimal percent = percentages.get(u);
            result.put(u, amount.multiply(percent).divide(BigDecimal.valueOf(100)));
        }
        return result;
    }
}

