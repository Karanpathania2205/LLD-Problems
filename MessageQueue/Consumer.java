package MessageQueue;

class Consumer {
    private final String consumerId;
    private final String name;

    public Consumer(String consumerId, String name) {
        this.consumerId = consumerId;
        this.name = name;
    }

    public void poll(String queueName) {
        Message message = QManager.getInstance().poll(queueName);

        if (message == null) {
            System.out.println(name + ": No message available");
            return;
        }

        try {
            System.out.println(name + " processing: " + message.getPayload());
            // Simulate processing
            if (Math.random() < 0.7) {
                QManager.getInstance().ack(queueName, message);
            } else {
                throw new RuntimeException("Processing failed");
            }
        } catch (Exception e) {
            QManager.getInstance().nack(queueName, message);
        }
    }
}

