package org.example;

import org.example.dto.Book;
import org.example.dto.Dvd;
import org.example.dto.Magazine;
import org.example.service.LibraryManager;
import org.example.service.LibraryManagerImpl;


public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("1", "book1", "author1", 50);
        Dvd dvd1 = new Dvd("2", "dvd1", 123, "director1");
        Magazine magazine1 = new Magazine("3", "magazine1", "publisher1");

        LibraryManager manager = new LibraryManagerImpl();
//        manager.displayItem(book1);
//        manager.displayItem(dvd1);
        manager.borrowItem(dvd1);
        manager.returnItem(book1);
        manager.displayItem(magazine1);
    }
}
