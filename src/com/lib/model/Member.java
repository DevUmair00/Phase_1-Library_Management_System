package com.lib.model;

import java.util.ArrayList;
import java.util.List;

public class Member extends Person {

    private final List<Book> borrowedBooks = new ArrayList<>();

    public Member( ){    }

    public Member(int id , String name)
    {
        setId(id);
        setName(name);
    }

    public void viewBorrowedBook()
    {
        for (Book book : borrowedBooks)
            System.out.println(book.toString());
    }

    public void addBorrowedBook(Book book){
        borrowedBooks.add(book);
    }

    public void removeBorrowedBook(Book book){
        borrowedBooks.remove(book);
    }

    public int getBorrowedBookCount(){
        return borrowedBooks.size();
    }

    public boolean hasBorrowedBook(Book book){
        return borrowedBooks.contains(book);
    }

    @Override
    public String toString(){
        return "\nMember ID : " + getId() + " - Name : " + getName();
    }

}
