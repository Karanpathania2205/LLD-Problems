package Splitwise;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

class ExactSplitStrategy implements SplitStrategy {
    public Map<User, BigDecimal> split(
            BigDecimal amount,
            List<User> users,
            Map<User, BigDecimal> exactAmounts
    ) {
        return exactAmounts;
    }
}

