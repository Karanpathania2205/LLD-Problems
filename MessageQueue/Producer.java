package MessageQueue;

class Producer {
    private final String producerId;
    private final String name;

    public Producer(String producerId, String name) {
        this.producerId = producerId;
        this.name = name;
    }

    public void send(String queueName, String payload) {
        Message message = new Message(payload);
        QManager.getInstance().publish(queueName, message);
        System.out.println("Producer sent: " + payload);
    }
}

