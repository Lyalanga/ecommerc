package com.example.vipodozi;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {

    private Product product;
    private ImageView productImage;
    private TextView productName;
    private TextView productPrice;
    private TextView productDescription;
    private Button addToCartButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        // Initialize views
        productImage = findViewById(R.id.productImage);
        productName = findViewById(R.id.productName);
        productPrice = findViewById(R.id.productPrice);
        productDescription = findViewById(R.id.productDescription);
        addToCartButton = findViewById(R.id.addToCartButton);

        // Get product ID from intent
        int productId = getIntent().getIntExtra("PRODUCT_ID", -1);

        if (productId != -1) {
            // In a real app, you would fetch the product from a database or API
            // For this example, we'll just get it from a dummy data source
            product = getProductById(productId);

            if (product != null) {
                displayProductDetails();
            } else {
                Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show();
                finish();
            }
        } else {
            Toast.makeText(this, "Invalid product", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private Product getProductById(int productId) {
        // This is a dummy implementation
        // In a real app, you would get this from a database or shared data source
        // For simplicity, we're recreating the product list here

        // Create a temporary list to find the product
        for (Product p : MainActivity.getDummyProductList()) {
            if (p.getId() == productId) {
                return p;
            }
        }
        return null;
    }

    private void displayProductDetails() {
        // Set product details to views
        productName.setText(product.getName());
        productPrice.setText(String.format("$%.2f", product.getPrice()));
        productDescription.setText(product.getDescription());
        productImage.setImageResource(product.getImageResourceId());

        // Set up add to cart button
        addToCartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // In a real app, you would add to a shared cart object or use a repository
                Toast.makeText(ProductDetailActivity.this,
                        product.getName() + " added to cart!", Toast.LENGTH_SHORT).show();

                // Optionally finish the activity or navigate back
                // finish();
            }
        });
    }
}