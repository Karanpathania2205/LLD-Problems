package MessageQueue;

class MessageTransaction {
    private final String messageId;
    private final String consumerId;
    private final TransactionStatus status;
    private final long timestamp;

    public MessageTransaction(String messageId, String consumerId, TransactionStatus status) {
        this.messageId = messageId;
        this.consumerId = consumerId;
        this.status = status;
        this.timestamp = System.currentTimeMillis();
    }
}

