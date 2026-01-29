package InventoryManagementSystem;

class ProductService {
    private final WarehouseManager warehouseManager = WarehouseManager.getInstance();

    public Order placeOrder(User user, String productId, int qty) {
        Warehouse warehouse = warehouseManager.findNearestWarehouse(
                user.getLocation(), productId);

        if (warehouse == null) {
            throw new RuntimeException("Product not available");
        }

        boolean reserved = warehouse.reserve(productId, qty);
        if (!reserved) {
            throw new RuntimeException("Insufficient stock");
        }

        return new Order("ORD-1", productId, qty, warehouse);
    }
}

