package com.lib;

import com.lib.model.Book;
import com.lib.model.Member;
import com.lib.service.Library;

import java.util.Scanner;

public class Main {

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while(true) {
            int option = menu(sc);

            if (option == 1) {

                while(true) {

                    int m_option = memberManagementMenu(sc);

                    if (m_option == 1) {
                        library.displayMembers();
                    } else if (m_option == 2) {
                        System.out.print("Enter The ID of the Member : ");
                        int m_id = sc.nextInt();
                        sc.nextLine();
                        library.displayMemberByID(m_id);
                    } else if (m_option == 3) {
                        System.out.print("Enter the ID of the Member : ");
                        int m_id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter the Name of the member : ");
                        String m_name = sc.nextLine();
                        library.addMember(m_id, m_name);
                    } else if (m_option == 4) {
                        System.out.print("Enter the ID of the Member : ");
                        int m_id = sc.nextInt();
                        sc.nextLine();
                        library.deleteMemberByID(m_id);
                    } else if (m_option == 5) {
                        System.out.print("Enter the ID of the Member : ");
                        int m_id = sc.nextInt();
                        sc.nextLine();
                        library.updateMemberByID(m_id, sc);
                    } else if (m_option == 6) {
                        break;
                    } else {
                        System.out.println("Choose Other Option (1-6)..... ");
                    }
                }
            }

            else if (option == 2) {

                while (true) {
                    int b_option = bookManagementMenu(sc);

                    if (b_option == 1) {
                        library.displayBooks();
                    } else if (b_option == 2) {
                        System.out.print("Enter The ID of the Book : ");
                        int b_id = sc.nextInt();
                        sc.nextLine();
                        library.displayBookByID(b_id);
                    } else if (b_option == 3) {
                        System.out.print("Enter the ID of the Book : ");
                        int b_id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter the Title of the Book : ");
                        String b_title = sc.nextLine();
                        System.out.print("Enter the Author of the Book : ");
                        String b_author = sc.nextLine();
                        library.addBook(b_id, b_title, b_author);
                    } else if (b_option == 4) {
                        System.out.print("Enter the ID of the Book : ");
                        int b_id = sc.nextInt();
                        sc.nextLine();
                        library.deleteBookByID(b_id);
                    } else if (b_option == 5) {
                        System.out.print("Enter the ID of the Book : ");
                        int b_id = sc.nextInt();
                        sc.nextLine();
                        library.updateBookByID(b_id, sc);
                    } else if (b_option == 6) {
                        break;
                    } else {
                        System.out.println("Choose Other Option (1-6)..... ");
                    }
                }
            }

            else if (option == 3) {

                System.out.print("Enter Member ID : ");
                int m_id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Book ID : ");
                int b_id = sc.nextInt();
                sc.nextLine();

                Member member = library.getMemberByID(m_id);
                Book book = library.getBookByID(b_id);

                if (member != null && book != null) {
                    library.issueBook(member , book);
                }
                else {
                    System.out.println("Member or Book is Not found...");
                }
            }

            else if (option == 4) {

                System.out.print("Enter Member ID : ");
                int m_id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Book ID : ");
                int b_id = sc.nextInt();
                sc.nextLine();

                Member member = library.getMemberByID(m_id);
                Book book = library.getBookByID(b_id);

                if (member != null && book != null) {
                    library.giveBackBook(member , book);
                }
                else {
                    System.out.println("Member or Book is Not found...");
                }
            }

            else if (option == 5) {
                break;
            }

            else {
                System.out.println("Choose the right option....! \n");
            }
        }

        sc.close();

    }

    public static int menu(Scanner sc){
        System.out.println("\n");
        System.out.println("1. Members Management");
        System.out.println("2. Books Management");
        System.out.println("3. Issue Book");
        System.out.println("4. Return Book");
        System.out.println("5. Exit");
        System.out.print("Enter your Choice : ");
        int choice = sc.nextInt();
        sc.nextLine();
        System.out.println("\n");
        return choice;
    }

    public static int memberManagementMenu(Scanner sc){
        System.out.println("\n");
        System.out.println("1. View All Members");
        System.out.println("2. View Member By ID");
        System.out.println("3. Add member");
        System.out.println("4. Delete Member");
        System.out.println("5. Update Member");
        System.out.println("6. Back");
        System.out.print("Enter your Choice : ");
        int choice = sc.nextInt();
        sc.nextLine();
        System.out.println("\n");
        return choice;
    }

    public static int bookManagementMenu(Scanner sc){
        System.out.println("\n");
        System.out.println("1. View All Book");
        System.out.println("2. View Book By ID");
        System.out.println("3. Add Book");
        System.out.println("4. Delete Book");
        System.out.println("5. Update Book");
        System.out.println("6. Back");
        System.out.print("Enter your Choice : ");
        int choice = sc.nextInt();
        sc.nextLine();
        System.out.println("\n");
        return choice;
    }

}