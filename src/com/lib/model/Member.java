package com.lib.model;

import java.util.ArrayList;
import java.util.List;

public class Member extends Person {

    public List<Book> borrowedBooks = new ArrayList<>(3);

    public Member( ){    }

    public Member(int id , String name)
    {
        setId(id);
        setName(name);
    }

    public void viewBorrowedBook()
    {
        for (Book book : borrowedBooks) System.out.println(book.toString());
    }

    @Override
    public String toString(){
        return "Member ID : " + getId() + " - Name : " + getName();
    }

}
