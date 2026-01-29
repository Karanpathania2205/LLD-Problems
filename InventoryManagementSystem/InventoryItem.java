package InventoryManagementSystem;

import java.util.concurrent.locks.ReentrantLock;

class InventoryItem {
    private final String productId;
    private int totalQty;
    private int availableQty;
    private int reservedQty;

    private final ReentrantLock lock = new ReentrantLock();

    public InventoryItem(String productId, int quantity) {
        this.productId = productId;
        this.totalQty = quantity;
        this.availableQty = quantity;
        this.reservedQty = 0;
    }

    public boolean reserve(int qty) {
        lock.lock();
        try {
            if (availableQty < qty) return false;
            availableQty -= qty;
            reservedQty += qty;
            return true;
        } finally {
            lock.unlock();
        }
    }

    public void confirm(int qty) {
        lock.lock();
        try {
            reservedQty -= qty;
            totalQty -= qty;
        } finally {
            lock.unlock();
        }
    }

    public void release(int qty) {
        lock.lock();
        try {
            reservedQty -= qty;
            availableQty += qty;
        } finally {
            lock.unlock();
        }
    }
}

