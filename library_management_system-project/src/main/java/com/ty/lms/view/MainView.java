package com.ty.lms.view;

import java.util.Scanner;

import com.ty.lms.controller.AuthController;
import com.ty.lms.controller.LibrarianController;
import com.ty.lms.controller.StudentController;
import com.ty.lms.model.Book;
import com.ty.lms.model.User;

public class MainView {

    static Scanner sc = new Scanner(System.in);
    static AuthController auth = new AuthController();
    static StudentController studentController = new StudentController();
    static LibrarianController librarianController = new LibrarianController();
    
    public static void start() {

        while (true) {
            System.out.println("\n===== LIBRARY MENU =====");

            System.out.println("1 Register");
            System.out.println("2 Login");
            System.out.println("3 Exit");

            int choice = sc.nextInt();
            switch (choice) {

                case 1: {
                    System.out.println("Enter name:");
                    String name = sc.next();

                    System.out.println("Enter email:");
                    String email = sc.next();

                    System.out.println("Enter contact:");
                    String contact = sc.next();

                    System.out.println("Enter gender:");
                    String gender = sc.next();

                    System.out.println("Enter password:");
                    String password = sc.next();

                    System.out.println("Enter role (STUDENT or LIBRARIAN):");
                    String role = sc.next();

                    User user = new User(name, email, contact, gender, role, password);

                    auth.register(user);

                    break;
                }
                case 2: {

                    System.out.println("Enter email:");
                    String email = sc.next();

                    System.out.println("Enter password:");
                    String password = sc.next();

                    User user = auth.login(email, password);

                    if (user != null) {
                        System.out.println("Login successful");

                        if (user.getRole().equalsIgnoreCase("STUDENT")) {
                            studentMenu(user.getId());
                        } else {
                            librarianMenu();
                        }

                    } else {
                        System.out.println("Invalid credentials");
                    }
                    break;
                }

                case 3: {
                    System.out.println("Thank you for using LMS");

                    System.exit(0);
                }

                default: {
                    System.out.println("Invalid choice");
                }
            }
        }
    }

    /* ================= STUDENT MENU ================= */

    public static void studentMenu(int studentId) {
        while (true) {
            System.out.println("\n===== STUDENT MENU =====");

            System.out.println("1 View All Books");
            System.out.println("2 Search Book");
            System.out.println("3 Request Book");
            System.out.println("4 Return Book");
            System.out.println("5 Logout");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    studentController.viewAllBooks();
                    break;
                }
                case 2: {

                    System.out.println("Enter book title:");
                    String title = sc.next();

                    studentController.searchBook(title);
                    break;
                }
                case 3: {

                    System.out.println("Enter book id to request:");
                    int bookId = sc.nextInt();

                    studentController.requestBook(bookId, studentId);
                    break;
                }
                case 4: {
                    System.out.println("Enter book id to return:");
                    int bookId = sc.nextInt();

                    studentController.returnBook(bookId);
                    break;
                }

                case 5: {
                    return;
                }

                default: {
                    System.out.println("Invalid choice");
                }
            }
        }
    }

    /* ================= LIBRARIAN MENU ================= */

    public static void librarianMenu() {
        while (true) {
            System.out.println("\n===== LIBRARIAN MENU =====");

            System.out.println("1 Add Book");
            System.out.println("2 View All Books");
            System.out.println("3 Update Book");
            System.out.println("4 View Pending Requests");
            System.out.println("5 Approve Request");
            System.out.println("6 Logout");

            int choice = sc.nextInt();
            switch (choice) {
                case 1: {

                    System.out.println("Enter book title:");
                    String title = sc.next();

                    System.out.println("Enter author:");
                    String author = sc.next();

                    Book book = new Book(title, author, true);
                    librarianController.addBook(book);
                    break;
                }

                case 2: {
                    librarianController.viewAllBooks();
                    break;
                }
                case 3: {
                    System.out.println("Enter book id:");
                    int id = sc.nextInt();

                    System.out.println("Enter new title:");
                    String title = sc.next();

                    System.out.println("Enter new author:");
                    String author = sc.next();

                    librarianController.updateBook(id, title, author);
                    break;
                }
                case 4: {
                    librarianController.viewRequests();
                    break;
                }
                case 5: {
                    System.out.println("Enter book id to approve:");
                    int bookId = sc.nextInt();

                    librarianController.approveRequest(bookId);
                    break;
                }
                case 6: {
                    return;
                }
                default: {
                    System.out.println("Invalid choice");
                }
            }
        }
    }
}