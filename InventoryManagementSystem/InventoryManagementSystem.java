package InventoryManagementSystem;

public class InventoryManagementSystem {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse(
                "WH-1", new Location(10, 10));
        warehouse.addInventory("P1", 10);

        WarehouseManager.getInstance().addWarehouse(warehouse);

        User user = new User("U1", new Location(12, 12));
        ProductService service = new ProductService();

        Order order = service.placeOrder(user, "P1", 2);
        order.confirm();

        System.out.println("Order confirmed successfully");
    }
}
