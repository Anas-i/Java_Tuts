package com.anas.Library;

public class LibraryItem {
    private int itemID;
    private String title;
    private String author;
    private boolean isAvailable;


    public LibraryItem(int itemID) {
        this.itemID = itemID;
    }

    public int getItemID(){
        return itemID;
    }

    public void setItemID(){
        this.itemID = itemID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }


    protected void checkout(){
        if (isAvailable){
            System.out.println("Thank you for checking out. Enjoy!");
            this.isAvailable = false;
        }
        else {
            System.out.println("The item is currently unavailable.");
        }
    }


    protected void returnItem(){
        if (!isAvailable){
            System.out.println("Thanks for returning. Hope you enjoyed it.");
            isAvailable = true;
        }
        else {
            System.out.println("The item already with us.");
        }
    }
}
