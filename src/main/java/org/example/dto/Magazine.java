package org.example.dto;

public class Magazine extends Item {
    private final String publisher;

    public Magazine(String id, String title, String publisher) {
        super(id, title);
        this.publisher = publisher;
    }

    public String getPublisher() {
        return this.publisher;
    }

    @Override
    public void display() {
        System.out.printf(
                "id: %s\n title: %s\n publisher: %s\n",
                this.getId(),
                this.getTitle(),
                this.getPublisher()
        );
    }
}
