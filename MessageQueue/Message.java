package MessageQueue;

import java.util.UUID;

class Message {
    private final String messageId;
    private final String payload;

    public Message(String payload) {
        this.messageId = UUID.randomUUID().toString();
        this.payload = payload;
    }

    public String getMessageId() {
        return messageId;
    }

    public String getPayload() {
        return payload;
    }
}

