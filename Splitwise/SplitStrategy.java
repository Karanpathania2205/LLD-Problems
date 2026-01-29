package Splitwise;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

interface SplitStrategy {
            Map<User, BigDecimal> split(
            BigDecimal amount,
            List<User> participants,
            Map<User, BigDecimal> meta
    );
}

