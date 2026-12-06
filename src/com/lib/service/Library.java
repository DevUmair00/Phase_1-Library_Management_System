package com.lib.service;

import com.lib.model.Book;
import com.lib.model.Member;

import java.util.ArrayList;
import java.util.Scanner;

public class Library implements Borrowable{

    public  Book newBook;
    public  Member newMember;

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    public Book getBookByID(int id){
        if (!books.isEmpty()) {
            for (Book book : books) {
                if (book.getId() == id) {
                    return book;
                }
            }
        }
        return null;
    }

    public void addBook(int id , String title , String  author){

        System.out.println("\n");

            newBook = new Book(id,title,author);
            books.add(newBook);
        System.out.println("\nBook Added Successfully.....");
    }

    public void deleteBookByID(int id){

        System.out.println("\n");

        if(books.isEmpty()){
            System.out.println("No any Book is Available!!");
            return;
        }

        for(Book book : books){
            if(book.getId() == id){
                if (book.getAvailable()) {
                    books.remove(book);
                }else {
                    System.out.println("Book is Currently Borrowed By someone You cannot delete it...");
                }
                return;
            }else{
                System.out.println("Book is Not Found");
            }
        }
    }

    public void displayBooks(){

        System.out.println("\n");

        if (!books.isEmpty()) {
            System.out.println("\nAvailable Books in Library are : \n");
            for (Book book : books) {
                System.out.println(book.toString());
            }
            return;
        }
        System.out.println("No any Book is Available!!");
    }

    public void updateBookByID(int id , Scanner sc){

        System.out.println("\n");

        if(books.isEmpty()){
            System.out.println("No any Book is Available!!");
            return;
        }

        Book book = getBookByID(id);

        if(book == null){
            System.out.println("Book is Not Found!!");
        }else {
            System.out.print("Enter Book new Title : ");
            String title = sc.nextLine();
            System.out.print("Enter Book Author Name : ");
            String author = sc.nextLine();

            book.setTitle(title);
            book.setAuthor(author);

            System.out.println("\nBook Updated " + book.getTitle() + " - Author : " + book.getAuthor() + " With the ID " + book.getId());
        }
    }


    public void displayBookByID(int id){

        System.out.println("\n");

        if(books.isEmpty()){
            System.out.println("No any Book is Available!!");
            return;
        }

        Book book = getBookByID(id);

        if(book == null){
            System.out.println("Book is Not Found!!");
        }else {
            System.out.println(book.toString());
        }
    }


    public Member getMemberByID(int id){
        if (!members.isEmpty()) {
            for (Member member : members) {
                if (member.getId() == id) {
                    return member;
                }
            }
        }
        return null;
    }

    public void addMember(int id , String name){
        newMember = new Member(id,name);
        members.add(newMember);
        System.out.println("\nMember Added Successfully.....");
    }

    public void deleteMemberByID(int id){
        if(members.isEmpty()){
            System.out.println("No any Member is Available!!");
            return;
        }

        for(Member member : members){
            if(member.getId() == id){
                members.remove(member);
                return;
            }
        }

        System.out.println("Member is Not Found");
    }


    public void displayMembers(){
        if (!members.isEmpty()) {
            System.out.println("Our Members are : \n");
            for (Member member : members) {
                System.out.println(member.toString());
            }
            return;
        }
        System.out.println("No any Member is the List!!");
    }

    public void updateMemberByID(int id , Scanner sc){
        if(members.isEmpty()){
            System.out.println("No any Member is Available!!");
            return;
        }

        Member member = getMemberByID(id);

        if(member == null){
            System.out.println("Member is Not Found!!");
        }else {
            System.out.print("Enter Member new Name : ");
            String name = sc.nextLine();

            member.setName(name);

            System.out.println("Member Updated " + member.getName() + " With the ID " + member.getId());
        }
    }


    public void displayMemberByID(int id){

        System.out.println("\n");

        if(members.isEmpty()){
            System.out.println("No any Member is Available!!");
            return;
        }

        Member member = getMemberByID(id);

        if(member == null){
            System.out.println("Member is Not Found!!");
        }else {
            System.out.println(member.toString());
        }
    }

    public void issueBook(Member member , Book book){

        System.out.println("\n");

        if (members.isEmpty()){
            System.out.println("No any Member Available...");
            return;
        }

        if(books.isEmpty()){
            System.out.println("No any Book Available...");
            return;
        }

        Member m = getMemberByID(member.getId());

        if (m == null){
            System.out.println("Member with ID " + member.getId() + " is not found.");
            return;
        }

        if (!book.getAvailable()){
            System.out.println("Book is already Borrowed by Someone..!");
            return;
        }

        if(m.getBorrowedBookCount() >=3){
            System.out.println("You have already borrowed 3 books...");
            return;
        }

        m.addBorrowedBook(book);
        book.setAvailable(false);

    }

    public void giveBackBook(Member member , Book book){

        System.out.println("\n");

        if (members.isEmpty()){
            System.out.println("No any Member Available...");
            return;
        }

        Member m = getMemberByID(member.getId());

        if (m == null){
            System.out.println("Member with ID " + member.getId() + " is not found.");
            return;
        }

        if(m.hasBorrowedBook(book)) {
            m.removeBorrowedBook(book);
            book.setAvailable(true);

            System.out.println("\nBook Returned Successfully....");
        }
        else
            System.out.println("This Book is Not Borrowed By You");

    }
}
