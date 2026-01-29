package InventoryManagementSystem;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

// singleton
class WarehouseManager {
    private static final WarehouseManager INSTANCE = new WarehouseManager();
    private final Map<String, Warehouse> warehouses = new ConcurrentHashMap<>();

    private WarehouseManager() {}

    public static WarehouseManager getInstance() {
        return INSTANCE;
    }

    public void addWarehouse(Warehouse warehouse) {
        warehouses.put(warehouse.toString(), warehouse);
    }

    public Warehouse findNearestWarehouse(Location userLocation, String productId) {
        Warehouse nearest = null;
        double minDist = Double.MAX_VALUE;

        for (Warehouse wh : warehouses.values()) {
            if (!wh.hasProduct(productId)) continue;

            double dist = wh.getLocation().distanceTo(userLocation);
            if (dist < minDist) {
                minDist = dist;
                nearest = wh;
            }
        }
        return nearest;
    }
}

