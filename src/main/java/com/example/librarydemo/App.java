package com.example.librarydemo;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryDAO dao = new LibraryDAO();

        while (true) {

            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Insert Book");
            System.out.println("2. Find Book By ID");
            System.out.println("3. Display All Books");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                Library b = new Library();

                System.out.print("Enter ID: ");
                b.setId(sc.nextInt());
                sc.nextLine();

                System.out.print("Enter Title: ");
                b.setTitle(sc.nextLine());

                System.out.print("Enter Author: ");
                b.setAuthor(sc.nextLine());

                System.out.print("Enter Category: ");
                b.setCategory(sc.nextLine());

                System.out.print("Enter Price: ");
                b.setPrice(sc.nextDouble());

                System.out.print("Enter Availability (0/1): ");
                b.setAvailable(sc.nextInt());

                dao.save(b);

                System.out.println("Book Saved Successfully");
                break;

            case 2:

                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();

                Library book = dao.findById(id);

                if (book != null) {
                    System.out.println("ID       : " + book.getId());
                    System.out.println("Title    : " + book.getTitle());
                    System.out.println("Author   : " + book.getAuthor());
                    System.out.println("Category : " + book.getCategory());
                    System.out.println("Price    : " + book.getPrice());
                    System.out.println("Available: " + book.getAvailable());
                } else {
                    System.out.println("Book Not Found");
                }
                break;

            case 3:

                List<Library> books = dao.findAll();

                if (books.isEmpty()) {
                    System.out.println("No Books Found");
                } else {
                    for (Library bk : books) {
                        System.out.println(
                                bk.getId() + " | " +
                                bk.getTitle() + " | " +
                                bk.getAuthor() + " | " +
                                bk.getCategory() + " | " +
                                bk.getPrice() + " | " +
                                bk.getAvailable());
                    }
                }
                break;

            case 4:

                System.out.print("Enter Book ID: ");
                int updateId = sc.nextInt();

                Library up = dao.findById(updateId);

                if (up != null) {

                    sc.nextLine();

                    System.out.print("New Title: ");
                    up.setTitle(sc.nextLine());

                    System.out.print("New Author: ");
                    up.setAuthor(sc.nextLine());

                    System.out.print("New Category: ");
                    up.setCategory(sc.nextLine());

                    System.out.print("New Price: ");
                    up.setPrice(sc.nextDouble());

                    System.out.print("New Availability (0/1): ");
                    up.setAvailable(sc.nextInt());

                    dao.update(up);

                    System.out.println("Book Updated Successfully");
                } else {
                    System.out.println("Book Not Found");
                }

                break;

            case 5:

                System.out.print("Enter Book ID: ");
                int deleteId = sc.nextInt();

                dao.delete(deleteId);

                System.out.println("Book Deleted Successfully");
                break;

            case 6:

                System.out.println("Thank You");
                sc.close();
                System.exit(0);

            default:

                System.out.println("Invalid Choice");
            }
        }
    }
}