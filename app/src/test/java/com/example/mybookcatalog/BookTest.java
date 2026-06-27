package com.example.mybookcatalog;

import org.junit.Test;
import static org.junit.Assert.*;

public class BookTest {
    @Test
    public void testBookCreation() {
        Book book = new Book("Title", "Author", "Genre", "Description");
        assertEquals("Title", book.getTitle());
        assertEquals("Author", book.getAuthor());
        assertEquals("Genre", book.getGenre());
        assertEquals("Description", book.getDescription());
    }
}
