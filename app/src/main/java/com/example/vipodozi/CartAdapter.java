package com.example.vipodozi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private List<CartItem> cartItems;
    private CartItemListener listener;

    // Interface for cart item interactions
    public interface CartItemListener {
        void onRemoveItem(int position);
        void onQuantityChanged(int position, int quantity);
    }

    public CartAdapter(List<CartItem> cartItems, CartItemListener listener) {
        this.cartItems = cartItems;
        this.listener = listener;
    }

    // Method to update the cart items
    public void updateCartItems(List<CartItem> newCartItems) {
        this.cartItems = newCartItems;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.cart_item, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem item = cartItems.get(position);
        Product product = item.getProduct();

        // Set product details
        holder.productName.setText(product.getName());
        holder.productPrice.setText(String.format("$%.2f", product.getPrice()));
        holder.quantityText.setText(String.valueOf(item.getQuantity()));
        holder.itemTotal.setText(String.format("$%.2f", item.getTotalPrice()));

        // Set product image
        holder.productImage.setImageResource(product.getImageResourceId());

        // Set click listeners
        holder.removeButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRemoveItem(holder.getAdapterPosition());
            }
        });

        holder.increaseButton.setOnClickListener(v -> {
            int currentQuantity = item.getQuantity();
            item.incrementQuantity();
            holder.quantityText.setText(String.valueOf(item.getQuantity()));
            if (listener != null) {
                listener.onQuantityChanged(holder.getAdapterPosition(), item.getQuantity());
            }
        });

        holder.decreaseButton.setOnClickListener(v -> {
            int currentQuantity = item.getQuantity();
            if (currentQuantity > 1) {
                item.decrementQuantity();
                holder.quantityText.setText(String.valueOf(item.getQuantity()));
                if (listener != null) {
                    listener.onQuantityChanged(holder.getAdapterPosition(), item.getQuantity());
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName;
        TextView productPrice;
        TextView quantityText;
        TextView itemTotal;
        ImageButton increaseButton;
        ImageButton decreaseButton;
        Button removeButton;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.productImage);
            productName = itemView.findViewById(R.id.productName);
            productPrice = itemView.findViewById(R.id.productPrice);
            quantityText = itemView.findViewById(R.id.quantityText);
            itemTotal = itemView.findViewById(R.id.itemTotal);
            increaseButton = itemView.findViewById(R.id.increaseButton);
            decreaseButton = itemView.findViewById(R.id.decreaseButton);
            removeButton = itemView.findViewById(R.id.removeButton);
        }
    }
}