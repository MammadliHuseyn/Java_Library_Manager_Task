package org.example.dto;

public class Dvd extends Item {
    private final int duration;
    private final String director;

    public Dvd(String id, String title, int duration, String director) {
        super(id, title);
        this.duration = duration;
        this.director = director;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getDirector() {
        return this.director;
    }

    @Override
    public void display() {
        System.out.printf(
                "id: %s\n title: %s\n duration: %d\n director: %s\n",
                this.getId(),
                this.getTitle(),
                this.getDuration(),
                this.getDirector()
        );
    }
}
