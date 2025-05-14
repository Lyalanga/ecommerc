package com.example.vipodozi;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CartAdapter cartAdapter;
    private TextView totalPriceText;
    private Button checkoutButton;
    private TextView emptyCartMessage;
    private List<CartItem> cartItems;
    private double totalPrice = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        // Initialize views
        recyclerView = findViewById(R.id.cartRecyclerView);
        totalPriceText = findViewById(R.id.totalPriceText);
        checkoutButton = findViewById(R.id.checkoutButton);
        emptyCartMessage = findViewById(R.id.emptyCartMessage);

        // Get cart items from CartManager
        cartItems = CartManager.getInstance().getCartItems();

        // Debug message to check cart status
        Toast.makeText(this, "Cart has " + cartItems.size() + " items", Toast.LENGTH_SHORT).show();

        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        cartAdapter = new CartAdapter(cartItems, new CartAdapter.CartItemListener() {
            @Override
            public void onRemoveItem(int position) {
                removeCartItem(position);
            }

            @Override
            public void onQuantityChanged(int position, int quantity) {
                updateCartItemQuantity(position, quantity);
            }
        });
        recyclerView.setAdapter(cartAdapter);

        // Set up checkout button
        checkoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processCheckout();
            }
        });

        // Update UI based on cart contents
        updateCartUI();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh cart items in case they changed
        cartItems = CartManager.getInstance().getCartItems(); // Refresh the list
        cartAdapter.updateCartItems(cartItems); // Update adapter with new items
        updateCartUI();
    }

    private void updateCartUI() {
        // Log cart info
        System.out.println("Cart contains " + cartItems.size() + " items");

        // Show/hide empty cart message
        if (cartItems.isEmpty()) {
            emptyCartMessage.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyCartMessage.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }

        // Calculate and display total price
        calculateTotalPrice();

        // Notify adapter of potential changes
        cartAdapter.notifyDataSetChanged();
    }

    private void calculateTotalPrice() {
        totalPrice = 0.0;
        for (CartItem item : cartItems) {
            totalPrice += item.getTotalPrice();
        }
        totalPriceText.setText(String.format("Total: $%.2f", totalPrice));

        // Enable/disable checkout button based on cart contents
        checkoutButton.setEnabled(!cartItems.isEmpty());
    }

    private void removeCartItem(int position) {
        if (position >= 0 && position < cartItems.size()) {
            CartItem removed = cartItems.get(position);

            // Update the cart in CartManager
            CartManager.getInstance().removeFromCart(removed.getProduct());

            // Also remove from local list to keep UI in sync
            cartItems.remove(position);

            cartAdapter.notifyItemRemoved(position);
            Toast.makeText(this, removed.getProduct().getName() + " removed from cart", Toast.LENGTH_SHORT).show();

            // Update UI after removal
            updateCartUI();
        }
    }

    private void updateCartItemQuantity(int position, int quantity) {
        if (position >= 0 && position < cartItems.size()) {
            CartItem item = cartItems.get(position);

            // Update quantity in CartManager
            CartManager.getInstance().updateQuantity(item.getProduct(), quantity);

            // Update UI after quantity change
            updateCartUI();
        }
    }

    private void processCheckout() {
        // In a real app, this would start the checkout process
        // For this example, we just show a toast
        Toast.makeText(this, "Proceeding to checkout with " + cartItems.size() +
                " items for $" + String.format("%.2f", totalPrice), Toast.LENGTH_LONG).show();

        // Clear the cart after checkout
        CartManager.getInstance().clearCart();
        cartItems.clear(); // Also clear local list
        updateCartUI();

        // In a real app, you would navigate to a checkout activity or fragment
    }
}