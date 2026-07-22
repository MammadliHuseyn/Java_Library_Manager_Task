package org.example.service;

import org.example.dto.Borrowable;
import org.example.dto.Displayable;
import org.example.dto.Returnable;

public class LibraryManagerImpl implements LibraryManager {

    @Override
    public void displayItem(Displayable item) {
        item.display();
    }

    @Override
    public void borrowItem(Borrowable item) {
        item.borrow();
    }

    @Override
    public void returnItem(Returnable item) {
        item.doReturn();
    }
}
