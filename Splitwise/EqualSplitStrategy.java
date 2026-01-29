package Splitwise;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class EqualSplitStrategy implements SplitStrategy {
    public Map<User, BigDecimal> split(
            BigDecimal amount,
            List<User> users,
            Map<User, BigDecimal> meta
    ) {
        BigDecimal share =
                amount.divide(BigDecimal.valueOf(users.size()), 2, RoundingMode.HALF_UP);

        Map<User, BigDecimal> result = new HashMap<>();
        for (User u : users) {
            result.put(u, share);
        }
        return result;
    }
}

