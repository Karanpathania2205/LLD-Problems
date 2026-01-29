package InventoryManagementSystem;

class User {
    private final String userId;
    private final Location location;

    public User(String userId, Location location) {
        this.userId = userId;
        this.location = location;
    }

    public Location getLocation() {
        return location;
    }
}

