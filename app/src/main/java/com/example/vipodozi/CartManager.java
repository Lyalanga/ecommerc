package com.example.vipodozi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Singleton class to manage cart items across activities
 */
public class CartManager {
    private static CartManager instance;
    private Map<Integer, CartItem> cartItemMap; // Using productId as key

    private CartManager() {
        cartItemMap = new HashMap<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    /**
     * Add a product to cart
     * @param product The product to add
     * @param quantity Initial quantity (default 1)
     */
    public void addToCart(Product product, int quantity) {
        if (product == null) return;

        if (cartItemMap.containsKey(product.getId())) {
            // Product already in cart, increase quantity
            CartItem existingItem = cartItemMap.get(product.getId());
            // Use incrementQuantity instead of setQuantity
            for (int i = 0; i < quantity; i++) {
                existingItem.incrementQuantity();
            }
        } else {
            // New product, add to cart
            cartItemMap.put(product.getId(), new CartItem(product, quantity));
        }
    }

    /**
     * Add a product with default quantity of 1
     */
    public void addToCart(Product product) {
        addToCart(product, 1);
    }

    /**
     * Remove a product from cart
     */
    public void removeFromCart(Product product) {
        if (product == null) return;
        cartItemMap.remove(product.getId());
    }

    /**
     * Update the quantity of a product in cart
     */
    public void updateQuantity(Product product, int newQuantity) {
        if (product == null || newQuantity <= 0) return;

        if (cartItemMap.containsKey(product.getId())) {
            CartItem item = cartItemMap.get(product.getId());
            item.setQuantity(newQuantity);
        }
    }

    /**
     * Get all cart items as a list
     */
    public List<CartItem> getCartItems() {
        return new ArrayList<>(cartItemMap.values());
    }

    /**
     * Get cart item count (number of different products)
     */
    public int getItemCount() {
        return cartItemMap.size();
    }

    /**
     * Get total quantity (sum of all product quantities)
     */
    public int getTotalQuantity() {
        int totalQuantity = 0;
        for (CartItem item : cartItemMap.values()) {
            totalQuantity += item.getQuantity();
        }
        return totalQuantity;
    }

    /**
     * Calculate total price of all items in cart
     */
    public double getTotalPrice() {
        double total = 0.0;
        for (CartItem item : cartItemMap.values()) {
            total += item.getTotalPrice();
        }
        return total;
    }

    /**
     * Clear all items from cart
     */
    public void clearCart() {
        cartItemMap.clear();
    }
}