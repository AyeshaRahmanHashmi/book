package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.io.File;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.Holder> {

    public interface OnBookClick { void onClick(Book book); }

    private final List<Book> books;
    private final OnBookClick listener;

    public BookAdapter(List<Book> books, OnBookClick listener) {
        this.books = books;
        this.listener = listener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_book, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        Book b = books.get(position);
        h.title.setText(b.title);
        h.author.setText(b.author);
        CoverLoader.load(h.cover, b.coverPath);
        h.itemView.setOnClickListener(v -> listener.onClick(b));
    }

    @Override
    public int getItemCount() { return books.size(); }

    static class Holder extends RecyclerView.ViewHolder {
        ImageView cover;
        TextView title, author;

        Holder(View v) {
            super(v);
            cover = v.findViewById(R.id.bookCover);
            title = v.findViewById(R.id.bookTitle);
            author = v.findViewById(R.id.bookAuthor);
        }
    }
}