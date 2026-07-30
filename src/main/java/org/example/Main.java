package org.example;

import model.Book;
import model.Member;

import operations.BookOperation;
import operations.MemberOperation;
import operations.IssueBookOperation;
import operations.ReturnBookOperation;
import operations.DisplayOperation;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookOperation bookOperation = new BookOperation();
        MemberOperation memberOperation = new MemberOperation();
        IssueBookOperation issueOperation = new IssueBookOperation();
        ReturnBookOperation returnOperation = new ReturnBookOperation();
        DisplayOperation displayOperation = new DisplayOperation();

        while (true) {

            System.out.println("\n=================================");
            System.out.println("   LIBRARY MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display Books");
            System.out.println("6. Display Members");
            System.out.println("7. Display Issue Records");
            System.out.println("0. Exit");

            System.out.print("\nEnter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Book Name : ");
                    String bookName = sc.nextLine();

                    System.out.print("Author Name : ");
                    String authorName = sc.nextLine();

                    System.out.print("Publisher : ");
                    String publisher = sc.nextLine();

                    System.out.print("Price : ");
                    double price = sc.nextDouble();

                    System.out.print("Quantity : ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    Book book = new Book(
                            bookName,
                            authorName,
                            publisher,
                            price,
                            quantity
                    );

                    bookOperation.addBook(book);

                    break;

                case 2:

                    System.out.print("Member Name : ");
                    String memberName = sc.nextLine();

                    System.out.print("Email : ");
                    String email = sc.nextLine();

                    System.out.print("Phone : ");
                    String phone = sc.nextLine();

                    Member member = new Member(
                            memberName,
                            email,
                            phone
                    );

                    memberOperation.addMember(member);

                    break;

                case 3:

                    System.out.print("Book ID : ");
                    int bookId = sc.nextInt();

                    System.out.print("Member ID : ");
                    int memberId = sc.nextInt();
                    sc.nextLine();

                    issueOperation.issueBook(bookId, memberId);

                    break;

                case 4:

                    System.out.print("Issue ID : ");
                    int issueId = sc.nextInt();
                    sc.nextLine();

                    returnOperation.returnBook(issueId);

                    break;

                case 5:

                    displayOperation.displayBooks();

                    break;

                case 6:

                    displayOperation.displayMembers();

                    break;

                case 7:

                    displayOperation.displayIssueRecords();

                    break;

                case 0:

                    System.out.println("\nThank You!");
                    System.out.println("Application Closed.");

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");

            }

        }

    }

}