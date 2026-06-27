package com.example.mybookcatalog;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class CategoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);

        String categoryName = getIntent().getStringExtra("category");
        
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
            if (categoryName != null) {
                getSupportActionBar().setTitle(categoryName);
            } else {
                getSupportActionBar().setTitle("All Categories");
            }
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        RecyclerView recyclerView = findViewById(R.id.rvCategoryBooks);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

            List<Book> allBooks = MainActivity.getBookData();
            List<Book> filteredBooks = new ArrayList<>();

            if (categoryName != null) {
                for (Book book : allBooks) {
                    if (book.getGenre().equalsIgnoreCase(categoryName)) {
                        filteredBooks.add(book);
                    }
                }
            } else {
                filteredBooks.addAll(allBooks);
            }

            BookHorizontalAdapter adapter = new BookHorizontalAdapter(this, filteredBooks, true, book -> {
                Intent intent = new Intent(CategoryActivity.this, BookDetailActivity.class);
                intent.putExtra("book", book);
                startActivity(intent);
            });
            recyclerView.setAdapter(adapter);
        }

        setupBottomNavigation();
    }

    private void setupBottomNavigation() {
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        if (bottomNav != null) {
            bottomNav.setSelectedItemId(R.id.nav_categories);
            bottomNav.setOnItemSelectedListener(item -> {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_home) {
                    startActivity(new Intent(this, MainActivity.class));
                    finish();
                    return true;
                } else if (itemId == R.id.nav_categories) {
                    return true;
                } else if (itemId == R.id.nav_cart) {
                    startActivity(new Intent(this, CartActivity.class));
                    finish();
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
