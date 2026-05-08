package com.ty.lms.model;

public class Book {

    private int id;
    private String title;
    private String author;
    private boolean available;
    private int studentId;
    private String status;

    public Book() {
    }

    public Book(String title, String author, boolean available) {
        this.title = title;
        this.author = author;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStatus() {
        return status;
    }
}