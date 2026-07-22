package org.example.dto;

public class Book extends Item {
    private final String author;
    private final int pageCount;

    public Book(String id, String title, String author, int pageCount) {
        super(id, title);
        this.author = author;
        this.pageCount = pageCount;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    @Override
    public void display() {
        System.out.printf(
                "id: %s\n title: %s\n author: %s\n page count: %d\n",
                this.getId(),
                this.getTitle(),
                this.getAuthor(),
                this.getPageCount()
        );
    }
}
