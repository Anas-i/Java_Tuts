package com.anas.Library;

public class TestLibrary {
    public static void main(String[] args) {
        Book book = new Book(8700255);
        System.out.println(book.getIsbn());
        System.out.println(book.getItemID());
        book.setIsbn("00aff4g");
        System.out.println(book.getIsbn());
    }
}
