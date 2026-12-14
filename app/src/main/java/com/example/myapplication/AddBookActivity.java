package com.example.myapplication;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/** Screen 3: form to add a book. Cover from files OR from the camera. */
public class AddBookActivity extends AppCompatActivity {

    private ImageView coverPreview;
    private TextInputLayout tilTitle, tilAuthor;
    private TextInputEditText inputTitle, inputAuthor;
    private DatabaseHelper db;

    private String coverPath = null;   // saved cover file in app storage
    private File pendingPhoto = null;  // file the camera is writing to

    // File picker (system picker, includes the Files app)
    private final ActivityResultLauncher<String> pickImage = registerForActivityResult(
            new ActivityResultContracts.GetContent(), uri -> {
                if (uri == null) return;
                String path = copyToAppStorage(uri);
                if (path != null) showCover(path);
                else Toast.makeText(this, "Couldn't read that image", Toast.LENGTH_SHORT).show();
            });

    // Camera (advanced feature)
    private final ActivityResultLauncher<Uri> takePhoto = registerForActivityResult(
            new ActivityResultContracts.TakePicture(), success -> {
                if (success && pendingPhoto != null) showCover(pendingPhoto.getAbsolutePath());
                else if (pendingPhoto != null) pendingPhoto.delete();
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

        db = new DatabaseHelper(this);
        coverPreview = findViewById(R.id.coverPreview);
        tilTitle = findViewById(R.id.tilTitle);
        tilAuthor = findViewById(R.id.tilAuthor);
        inputTitle = findViewById(R.id.inputTitle);
        inputAuthor = findViewById(R.id.inputAuthor);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        if (savedInstanceState != null) {
            coverPath = savedInstanceState.getString("cover");
            String p = savedInstanceState.getString("pending");
            if (p != null) pendingPhoto = new File(p);
            if (coverPath != null) showCover(coverPath);
        }

        findViewById(R.id.btnGallery).setOnClickListener(v -> pickImage.launch("image/*"));

        findViewById(R.id.btnCamera).setOnClickListener(v -> {
            try {
                pendingPhoto = newCoverFile();
                Uri uri = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", pendingPhoto);
                takePhoto.launch(uri);
            } catch (Exception e) {
                Toast.makeText(this, "No camera available", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.btnSave).setOnClickListener(v -> saveBook());
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        out.putString("cover", coverPath);
        out.putString("pending", pendingPhoto == null ? null : pendingPhoto.getAbsolutePath());
    }

    private void saveBook() {
        String title = text(inputTitle);
        String author = text(inputAuthor);
        tilTitle.setError(null);
        tilAuthor.setError(null);

        boolean ok = true;
        if (title.isEmpty()) { tilTitle.setError("Please enter a title"); ok = false; }
        if (author.isEmpty()) { tilAuthor.setError("Please enter an author"); ok = false; }
        if (!ok) return;

        db.insertBook(title, author, coverPath);
        Toast.makeText(this, "Book added", Toast.LENGTH_SHORT).show();
        finish();
    }

    private String text(TextInputEditText e) {
        return e.getText() == null ? "" : e.getText().toString().trim();
    }

    private void showCover(String path) {
        coverPath = path;
        Glide.with(this).load(new File(path)).centerCrop().into(coverPreview);
    }

    private File newCoverFile() {
        File dir = new File(getFilesDir(), "covers");
        if (!dir.exists()) dir.mkdirs();
        return new File(dir, "cover_" + System.currentTimeMillis() + ".jpg");
    }

    /** Copies the picked image into private storage so it never disappears. */
    private String copyToAppStorage(Uri uri) {
        File dest = newCoverFile();
        try (InputStream in = getContentResolver().openInputStream(uri);
             OutputStream out = new FileOutputStream(dest)) {
            if (in == null) return null;
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
            return dest.getAbsolutePath();
        } catch (IOException e) {
            return null;
        }
    }
}