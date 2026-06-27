package com.example.mybookcatalog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends ArrayAdapter<Book> implements Filterable {

    private List<Book> originalList;
    private List<Book> filteredList;
    private BookFilter filter;

    public BookAdapter(@NonNull Context context, @NonNull List<Book> books) {
        super(context, 0, books);
        this.originalList = new ArrayList<>(books);
        this.filteredList = books;
    }

    @Override
    public int getCount() {
        return filteredList.size();
    }

    @Nullable
    @Override
    public Book getItem(int position) {
        return filteredList.get(position);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Book book = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_book, parent, false);
        }

        TextView title = convertView.findViewById(R.id.bookTitle);
        TextView author = convertView.findViewById(R.id.bookAuthor);
        TextView genre = convertView.findViewById(R.id.bookGenre);

        if (book != null) {
            title.setText(book.getTitle());
            author.setText(book.getAuthor());
            if (genre != null) {
                genre.setText(book.getGenre());
            }
        }

        return convertView;
    }

    @NonNull
    @Override
    public Filter getFilter() {
        if (filter == null) {
            filter = new BookFilter();
        }
        return filter;
    }

    private class BookFilter extends Filter {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            FilterResults results = new FilterResults();
            if (constraint == null || constraint.length() == 0) {
                results.values = originalList;
                results.count = originalList.size();
            } else {
                String filterString = constraint.toString().toLowerCase();
                List<Book> newList = new ArrayList<>();
                for (Book book : originalList) {
                    if (book.getTitle().toLowerCase().contains(filterString) ||
                        book.getAuthor().toLowerCase().contains(filterString)) {
                        newList.add(book);
                    }
                }
                results.values = newList;
                results.count = newList.size();
            }
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            filteredList = (List<Book>) results.values;
            notifyDataSetChanged();
        }
    }
}
