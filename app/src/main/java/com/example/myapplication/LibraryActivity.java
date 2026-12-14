package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.ArrayList;
import java.util.List;

/** Screen 2: RecyclerView of books + floating add button. */
public class LibraryActivity extends AppCompatActivity {

    private final List<Book> books = new ArrayList<>();
    private BookAdapter adapter;
    private DatabaseHelper db;
    private TextView emptyText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_library);

        db = new DatabaseHelper(this);
        emptyText = findViewById(R.id.emptyText);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new BookAdapter(books, book -> {
            Intent i = new Intent(this, BookDetailActivity.class);
            i.putExtra(BookDetailActivity.EXTRA_ID, book.id);
            startActivity(i);
        });
        recyclerView.setAdapter(adapter);

        findViewById(R.id.fabAdd).setOnClickListener(v ->
                startActivity(new Intent(this, AddBookActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        books.clear();
        books.addAll(db.getAllBooks()); // reload so new/deleted books show up
        adapter.notifyDataSetChanged();
        emptyText.setVisibility(books.isEmpty() ? View.VISIBLE : View.GONE);
    }
}