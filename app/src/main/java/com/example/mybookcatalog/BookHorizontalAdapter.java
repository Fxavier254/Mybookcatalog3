package com.example.mybookcatalog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class BookHorizontalAdapter extends RecyclerView.Adapter<BookHorizontalAdapter.ViewHolder> {

    private final List<Book> books;
    private final boolean isFeatured;
    private final OnBookClickListener listener;
    private final LayoutInflater inflater;

    public interface OnBookClickListener {
        void onBookClick(Book book);
    }

    public BookHorizontalAdapter(Context context, List<Book> books, boolean isFeatured, OnBookClickListener listener) {
        this.books = books;
        this.isFeatured = isFeatured;
        this.listener = listener;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutId = isFeatured ? R.layout.item_book_featured : R.layout.item_book_recommended;
        View view = inflater.inflate(layoutId, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Book book = books.get(position);
        holder.title.setText(book.getTitle());
        holder.author.setText(book.getAuthor());
        if (holder.rating != null) {
            holder.rating.setText(String.valueOf(book.getRating()));
        }
        if (holder.price != null) {
            holder.price.setText("KSh " + book.getPrice());
        }
        if (holder.genre != null) {
            holder.genre.setText(book.getGenre());
        }
        holder.cover.setImageResource(book.getImageResId());

        holder.itemView.setOnClickListener(v -> listener.onBookClick(book));
        if (holder.btnViewDetails != null) {
            holder.btnViewDetails.setOnClickListener(v -> listener.onBookClick(book));
        }
    }

    @Override
    public int getItemCount() {
        return books.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView cover;
        TextView title, author, rating, genre, price;
        MaterialButton btnViewDetails;

        ViewHolder(View view) {
            super(view);
            cover = view.findViewById(R.id.bookCover);
            title = view.findViewById(R.id.bookTitle);
            author = view.findViewById(R.id.bookAuthor);
            rating = view.findViewById(R.id.bookRating);
            genre = view.findViewById(R.id.bookGenre);
            price = view.findViewById(R.id.bookPrice);
            btnViewDetails = view.findViewById(R.id.btnViewDetails);
        }
    }
}
