package com.example.mybookcatalog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class CartActivity extends AppCompatActivity {

    private RecyclerView rvCartItems;
    private CartAdapter adapter;
    private View emptyCartView, cartContentView;
    private TextView tvSubtotal, tvTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        emptyCartView = findViewById(R.id.emptyCartView);
        cartContentView = findViewById(R.id.cartContentView);
        rvCartItems = findViewById(R.id.rvCartItems);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvTotal = findViewById(R.id.tvTotal);

        rvCartItems.setLayoutManager(new LinearLayoutManager(this));
        
        updateCartUI();

        MaterialButton btnStartShopping = findViewById(R.id.btnStartShopping);
        if (btnStartShopping != null) {
            btnStartShopping.setOnClickListener(v -> {
                Intent intent = new Intent(CartActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            });
        }

        MaterialButton btnCheckout = findViewById(R.id.btnCheckout);
        if (btnCheckout != null) {
            btnCheckout.setOnClickListener(v -> {
                startActivity(new Intent(CartActivity.this, PaymentActivity.class));
            });
        }

        setupBottomNavigation();
    }

    private void updateCartUI() {
        if (CartManager.getInstance().getCartItems().isEmpty()) {
            emptyCartView.setVisibility(View.VISIBLE);
            cartContentView.setVisibility(View.GONE);
        } else {
            emptyCartView.setVisibility(View.GONE);
            cartContentView.setVisibility(View.VISIBLE);
            
            adapter = new CartAdapter(this, CartManager.getInstance().getCartItems(), this::updateTotals);
            rvCartItems.setAdapter(adapter);
            updateTotals();
        }
    }

    private void updateTotals() {
        int subtotal = CartManager.getInstance().getSubtotal();
        tvSubtotal.setText("KSh " + subtotal);
        tvTotal.setText("KSh " + subtotal);
        if (CartManager.getInstance().getCartItems().isEmpty()) {
            updateCartUI();
        }
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        if (bottomNav != null) {
            ViewCompat.setOnApplyWindowInsetsListener(bottomNav, (v, windowInsets) -> {
                Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(0, 0, 0, insets.bottom);
                return windowInsets;
            });

            bottomNav.setSelectedItemId(R.id.nav_cart);
            bottomNav.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    startActivity(new Intent(this, MainActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_categories) {
                    startActivity(new Intent(this, CategoryActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_cart) {
                    return true;
                } else if (itemId == R.id.nav_profile) {
                    startActivity(new Intent(this, ProfileActivity.class));
                    finish();
                    return true;
                }
                return false;
            });
        }
    }
}
