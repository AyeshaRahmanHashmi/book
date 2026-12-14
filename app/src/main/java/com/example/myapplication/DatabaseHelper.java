package com.example.myapplication;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/** SQLite storage for books. */
public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "library.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE books (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "author TEXT NOT NULL, " +
                "cover TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS books");
        onCreate(db);
    }

    public long insertBook(String title, String author, String cover) {
        ContentValues v = new ContentValues();
        v.put("title", title);
        v.put("author", author);
        v.put("cover", cover);
        return getWritableDatabase().insert("books", null, v);
    }

    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        try (Cursor c = getReadableDatabase().query("books", null, null, null, null, null, "id DESC")) {
            while (c.moveToNext()) list.add(fromCursor(c));
        }
        return list;
    }

    public Book getBook(long id) {
        try (Cursor c = getReadableDatabase().query("books", null, "id = ?",
                new String[]{String.valueOf(id)}, null, null, null)) {
            return c.moveToFirst() ? fromCursor(c) : null;
        }
    }

    public void deleteBook(long id) {
        getWritableDatabase().delete("books", "id = ?", new String[]{String.valueOf(id)});
    }

    public int countBooks() {
        try (Cursor c = getReadableDatabase().rawQuery("SELECT COUNT(*) FROM books", null)) {
            c.moveToFirst();
            return c.getInt(0);
        }
    }

    private Book fromCursor(Cursor c) {
        return new Book(
                c.getLong(c.getColumnIndexOrThrow("id")),
                c.getString(c.getColumnIndexOrThrow("title")),
                c.getString(c.getColumnIndexOrThrow("author")),
                c.getString(c.getColumnIndexOrThrow("cover")));
    }
}