package InventoryManagementSystem;

class Order {
    private final String orderId;
    private final String productId;
    private final int quantity;
    private final Warehouse warehouse;
    private OrderStatus status;

    public Order(String orderId, String productId, int quantity, Warehouse warehouse) {
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
        this.warehouse = warehouse;
        this.status = OrderStatus.PENDING;
    }

    public void confirm() {
        warehouse.confirm(productId, quantity);
        status = OrderStatus.CONFIRMED;
    }

    public void cancel() {
        warehouse.release(productId, quantity);
        status = OrderStatus.CANCELLED;
    }
}

