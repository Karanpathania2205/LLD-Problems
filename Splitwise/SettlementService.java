package Splitwise;

import java.math.BigDecimal;

class SettlementService {

    public void settle(User from, User to, BigDecimal amount, BalanceSheet sheet) {
        sheet.updateBalance(from, amount.negate());
        sheet.updateBalance(to, amount);
    }
}

