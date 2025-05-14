package com.example.vipodozi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private List<Product> productList;
    private ProductAdapter productAdapter;
    private FloatingActionButton cartButton;
    private TextView cartBadgeText;
    private View cartBadge;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        recyclerView = findViewById(R.id.recyclerView);
        cartButton = findViewById(R.id.cartButton);
        cartBadge = findViewById(R.id.cartBadge);
        cartBadgeText = findViewById(R.id.cartBadgeText);

        // Set up the product list
        setupProductList();

        // Set up the RecyclerView
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        productAdapter = new ProductAdapter(productList, new ProductAdapter.OnProductClickListener() {
            @Override
            public void onProductClick(Product product) {
                // Show product details
                Toast.makeText(MainActivity.this, "Selected: " + product.getName(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAddToCartClick(Product product) {
                // Add to cart and update UI
                addToCart(product);
            }
        });
        recyclerView.setAdapter(productAdapter);

        // Set up cart button click
        cartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Open the cart activity
                Intent intent = new Intent(MainActivity.this, CartActivity.class);
                startActivity(intent);
            }
        });

        // Update the cart badge
        updateCartBadge();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Update cart badge when returning to this activity
        updateCartBadge();
    }

    private void setupProductList() {
        productList = getDummyProductList(); // Call static method here
    }

    /** ✅ ADD THIS STATIC METHOD to allow access from other classes like ProductDetailActivity */
    public static List<Product> getDummyProductList() {
        List<Product> products = new ArrayList<>();
        products.add(new Product(1, "Luxury Lipstick", "Long-lasting color with moisturizing formula", 24.99, R.drawable.lipstick));
        products.add(new Product(2, "Foundation SPF 30", "Medium coverage, natural finish with sun protection", 34.99, R.drawable.foundation_spf));
        products.add(new Product(3, "Mascara Volume+", "Volumizing mascara for dramatic lashes", 19.99, R.drawable.mascara_volume));
        products.add(new Product(4, "Eyeshadow Palette", "12 highly pigmented shades", 45.99, R.drawable.eyeshadow_palette));
        products.add(new Product(5, "Facial Cleanser", "Gentle daily cleanser for all skin types", 22.99, R.drawable.facial_cleanser));
        products.add(new Product(6, "Night Cream", "Regenerative night cream with hyaluronic acid", 29.99, R.drawable.night_cream));
        products.add(new Product(7, "Blush Duo", "Natural flush in two complementary shades", 18.99, R.drawable.blush_duo));
        products.add(new Product(8, "Setting Spray", "Long-lasting makeup setting spray", 15.99, R.drawable.setting_spray));
        return products;
    }

    private void addToCart(Product product) {
        // Add the product to the cart manager
        CartManager.getInstance().addToCart(product);

        // Show confirmation to user
        Toast.makeText(this, product.getName() + " added to cart", Toast.LENGTH_SHORT).show();

        // Update the cart badge
        updateCartBadge();
    }

    private void updateCartBadge() {
        int itemCount = CartManager.getInstance().getTotalQuantity();

        // Debug log
        System.out.println("Cart total quantity: " + itemCount);

        if (itemCount > 0) {
            cartBadge.setVisibility(View.VISIBLE);
            cartBadgeText.setText(String.valueOf(itemCount));
        } else {
            cartBadge.setVisibility(View.GONE);
        }
    }
}
