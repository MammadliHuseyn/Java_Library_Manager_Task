package org.example.dto;


public abstract class Item implements Displayable, Borrowable, Returnable {
    private final String id;
    private final String title;

    Item(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    @Override
    public void doReturn() {
        System.out.printf(
                "id: %s\n title: %s\n RETURNED!",
                this.getId(),
                this.getTitle()
        );
    }

    @Override
    public void borrow() {
        System.out.printf(
                "id: %s\n title: %s\n BORROWED!",
                this.getId(),
                this.getTitle()
        );
    }
}
