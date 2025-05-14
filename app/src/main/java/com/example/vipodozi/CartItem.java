package com.example.vipodozi;

/**
 * Represents an item in the shopping cart with a product and quantity
 */
public class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        // Ensure quantity is always at least 1
        this.quantity = Math.max(1, quantity);
    }

    /**
     * Increment the quantity by 1
     */
    public void incrementQuantity() {
        this.quantity++;
    }

    /**
     * Decrement the quantity by 1, ensuring it doesn't go below 1
     */
    public void decrementQuantity() {
        if (this.quantity > 1) {
            this.quantity--;
        }
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }
}