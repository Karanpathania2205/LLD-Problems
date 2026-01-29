package ATM;

import java.time.LocalDateTime;

class Transaction {
    private final String transactionId;
    private final String accountId;
    private final TransactionType type;
    private final TransactionStatus status;
    private final LocalDateTime timestamp;

    public Transaction(String id, String accountId,
                       TransactionType type, TransactionStatus status) {
        this.transactionId = id;
        this.accountId = accountId;
        this.type = type;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }
}

