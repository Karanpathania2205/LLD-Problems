package InventoryManagementSystem;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class Warehouse {
    private final String warehouseId;
    private final Location location;
    private final Map<String, InventoryItem> inventory = new ConcurrentHashMap<>();

    public Warehouse(String warehouseId, Location location) {
        this.warehouseId = warehouseId;
        this.location = location;
    }

    public Location getLocation() {
        return location;
    }

    public void addInventory(String productId, int qty) {
        inventory.put(productId, new InventoryItem(productId, qty));
    }

    public boolean reserve(String productId, int qty) {
        InventoryItem item = inventory.get(productId);
        return item != null && item.reserve(qty);
    }

    public void confirm(String productId, int qty) {
        inventory.get(productId).confirm(qty);
    }

    public void release(String productId, int qty) {
        inventory.get(productId).release(qty);
    }

    public boolean hasProduct(String productId) {
        return inventory.containsKey(productId);
    }
}

