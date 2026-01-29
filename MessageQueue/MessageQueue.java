package MessageQueue;

public class MessageQueue {
    public static void main(String[] args) {

        QManager qManager = QManager.getInstance();
        qManager.createQueue("orders");

        Producer producer = new Producer("p1", "OrderProducer");
        Consumer c1 = new Consumer("c1", "Consumer-1");
        Consumer c2 = new Consumer("c2", "Consumer-2");

        producer.send("orders", "Order-1");
        producer.send("orders", "Order-2");
        producer.send("orders", "Order-3");

        c1.poll("orders");
        c2.poll("orders");
        c1.poll("orders");
        c2.poll("orders");
    }
}
