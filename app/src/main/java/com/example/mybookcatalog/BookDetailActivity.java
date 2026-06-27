package com.example.mybookcatalog;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;

public class BookDetailActivity extends AppCompatActivity {

    private static final String TAG = "BookDetailActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        Book book = (Book) getIntent().getSerializableExtra("book");

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        if (book != null) {
            ImageView cover = findViewById(R.id.detailCover);
            TextView title = findViewById(R.id.detailTitle);
            TextView author = findViewById(R.id.detailAuthor);
            TextView genre = findViewById(R.id.detailGenre);
            TextView price = findViewById(R.id.detailPrice);
            TextView description = findViewById(R.id.detailDescription);
            MaterialButton buyButton = findViewById(R.id.buyButton);
            MaterialButton addToCartButton = findViewById(R.id.addToCartButton);

            if (cover != null) cover.setImageResource(book.getImageResId());
            if (title != null) title.setText(book.getTitle());
            if (author != null) author.setText("Author: " + book.getAuthor());
            if (genre != null) genre.setText(book.getGenre());
            if (price != null) price.setText("KSh " + book.getPrice());
            if (description != null) description.setText(book.getDescription());

            if (addToCartButton != null) {
                addToCartButton.setOnClickListener(v -> {
                    CartManager.getInstance().addToCart(book);
                    Toast.makeText(this, book.getTitle() + " added to cart", Toast.LENGTH_SHORT).show();
                });
            }

            if (buyButton != null) {
                buyButton.setOnClickListener(v -> {
                    CartManager.getInstance().addToCart(book);
                    startActivity(new Intent(this, CartActivity.class));
                });
            }

            Log.d(TAG, "Viewing details for: " + book.getTitle());
        } else {
            Log.e(TAG, "Book object is null");
            Toast.makeText(this, "Error loading book details", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}
