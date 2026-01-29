package InventoryManagementSystem;

class Product {
    private final String productId;
    private final String name;
    private final InventoryCategory category;
    private final double price;

    public Product(String productId, String name, InventoryCategory category, double price) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getProductId() {
        return productId;
    }

    public InventoryCategory getCategory() {
        return category;
    }
}

