package com.anas.Library;

class Book extends LibraryItem{
    private String isbn;

    public Book(int itemID) {
        super(itemID);
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
