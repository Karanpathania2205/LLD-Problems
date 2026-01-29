package ATM;

import java.util.HashMap;
import java.util.Map;

class ATMInventory {
    private final Map<Integer, Integer> cashInventory = new HashMap<>();

    public ATMInventory() {
        cashInventory.put(100, 10);
        cashInventory.put(500, 10);
    }

    public synchronized boolean canDispense(double amount) {
        int totalCash = cashInventory.entrySet()
                .stream()
                .mapToInt(e -> e.getKey() * e.getValue())
                .sum();
        return amount <= totalCash;
    }

    public synchronized void dispenseCash(double amount) {
        if (!canDispense(amount)) {
            throw new RuntimeException("ATM has insufficient cash");
        }
        // simplified logic
    }
}

