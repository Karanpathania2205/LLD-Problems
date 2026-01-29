package MessageQueue;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class QManager {
    private static final QManager INSTANCE = new QManager();
    private final Map<String, Queue> queues = new ConcurrentHashMap<>();

    private QManager() {}

    public static QManager getInstance() {
        return INSTANCE;
    }

    public void createQueue(String queueName) {
        queues.putIfAbsent(queueName, new Queue(queueName));
    }

    public void publish(String queueName, Message message) {
        Queue queue = queues.get(queueName);
        if (queue == null) {
            throw new IllegalArgumentException("Queue not found");
        }
        queue.addMessage(message);
    }

    public Message poll(String queueName) {
        Queue queue = queues.get(queueName);
        return queue.pollMessage();
    }

    public void ack(String queueName, Message message) {
        System.out.println("ACK: " + message.getPayload());
    }

    public void nack(String queueName, Message message) {
        System.out.println("NACK, requeueing: " + message.getPayload());
        queues.get(queueName).requeueMessage(message);
    }
}

