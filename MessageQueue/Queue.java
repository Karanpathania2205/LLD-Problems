package MessageQueue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

class Queue {
    private final String queueName;
    private final BlockingQueue<Message> messages;

    public Queue(String queueName) {
        this.queueName = queueName;
        this.messages = new LinkedBlockingQueue<>();
    }

    public void addMessage(Message message) {
        messages.offer(message);
    }

    public Message pollMessage() {
        return messages.poll();
    }

    public void requeueMessage(Message message) {
        messages.offer(message);
    }

    public String getQueueName() {
        return queueName;
    }
}

