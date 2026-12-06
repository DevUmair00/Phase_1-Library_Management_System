package com.lib.model;

public class Book extends Item {

    private String author ;
    private boolean isAvailable;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean getAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public Book( ){    }

    public Book(int id , String title , String author){
        setId(id);
        setTitle(title);
        this.author = author;
        this.isAvailable = true;
    }


    public Book(int id , String title , String author , boolean isAvailable){
        setId(id);
        setTitle(title);
        this.author = author;
        this.isAvailable = isAvailable;
    }

    @Override
    public String toString()
    {
        return "ID : " + getId() + " -  Title : " + getTitle() + " -  Author Name : " + author + " -  Item Available : " + isAvailable + "\n";
    }

}
