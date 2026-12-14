package com.example.myapplication;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.io.File;

/** Screen 4: book details + delete (receives the book id through an Intent extra). */
public class BookDetailActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "book_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        DatabaseHelper db = new DatabaseHelper(this);
        long id = getIntent().getLongExtra(EXTRA_ID, -1);
        Book book = db.getBook(id);
        if (book == null) { finish(); return; }

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        ((TextView) findViewById(R.id.detailTitle)).setText(book.title);
        ((TextView) findViewById(R.id.detailAuthor)).setText("by " + book.author);

        CoverLoader.load((ImageView) findViewById(R.id.detailCover), book.coverPath);

        findViewById(R.id.btnDelete).setOnClickListener(v ->
                new MaterialAlertDialogBuilder(this)
                        .setTitle("Delete this book?")
                        .setMessage("\"" + book.title + "\" will be removed from your library.")
                        .setPositiveButton("Delete", (d, w) -> {
                            if (book.coverPath != null && !book.coverPath.startsWith(CoverLoader.RES_PREFIX)) {
                                new File(book.coverPath).delete();
                            }
                            db.deleteBook(book.id);
                            finish();
                        })
                        .setNegativeButton("Cancel", null)
                        .show());
    }
}

