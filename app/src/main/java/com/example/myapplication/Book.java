package com.example.myapplication;

public class Book {
    public long id;
    public String title;
    public String author;
    public String coverPath; // file inside the app's private storage (may be null)

    public Book(long id, String title, String author, String coverPath) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.coverPath = coverPath;
    }
}