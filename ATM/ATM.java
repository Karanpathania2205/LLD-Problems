package ATM;

import java.util.UUID;

class ATM {
    private final ATMInventory inventory = new ATMInventory();

    public Transaction performTransaction(Card card, String pin, ATMOperation operation) {
        if (!card.validatePin(pin)) {
            return new Transaction(
                    UUID.randomUUID().toString(),
                    card.getLinkedAccount().getAccountId(),
                    operation.getType(),
                    TransactionStatus.FAILED
            );
        }

        try {
            operation.perform(card.getLinkedAccount(), inventory);
            return new Transaction(
                    UUID.randomUUID().toString(),
                    card.getLinkedAccount().getAccountId(),
                    operation.getType(),
                    TransactionStatus.SUCCESS
            );
        } catch (Exception e) {
            return new Transaction(
                    UUID.randomUUID().toString(),
                    card.getLinkedAccount().getAccountId(),
                    operation.getType(),
                    TransactionStatus.FAILED
            );
        }
    }
}

