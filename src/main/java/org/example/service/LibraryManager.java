package org.example.service;

import org.example.dto.Borrowable;
import org.example.dto.Displayable;
import org.example.dto.Returnable;

public interface LibraryManager {
    void displayItem(Displayable item);
    void borrowItem(Borrowable item);
    void returnItem(Returnable item);
}
