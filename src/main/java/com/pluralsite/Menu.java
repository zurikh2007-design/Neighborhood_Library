package com.pluralsite;
import java.util.Scanner;

public class Menu {

    public static void main(String[] args) {
        String input = "";
        String inputYN = "";
        String name;
        Scanner scanner = new Scanner(System.in);

        Books[] books = {
                new Books(1001, "978-0134685991", "Java Programming Basics", false),
                new Books(1002, "978-0135166307", "Advanced Java Development", false),
                new Books(1003, "978-1492056270", "Learning Python", false),
                new Books(1004, "978-0132350884", "Clean Code", false),
                new Books(1005, "978-0321356680", "Effective Java", false),
                new Books(1006, "978-0135957059", "The Art of Programming", false),
                new Books(1007, "978-0596007126", "Head First Design Patterns", false),
                new Books(1008, "978-0134494166", "Software Engineering", false),
                new Books(1009, "978-1617294945", "Spring in Action", false),
                new Books(1010, "978-0134757599", "Refactoring", false),
                new Books(1011, "978-0262033848", "Introduction to Algorithms", false),
                new Books(1012, "978-0131103627", "The C Programming Language", false),
                new Books(1013, "978-1449331818", "Learning SQL", false),
                new Books(1014, "978-1491950357", "JavaScript: The Definitive Guide", false),
                new Books(1015, "978-0135957059", "Modern Software Development", false),
                new Books(1016, "978-0201633610", "Design Patterns", false),
                new Books(1017, "978-0137081073", "The Clean Coder", false),
                new Books(1018, "978-0596517748", "Java Cookbook", false),
                new Books(1019, "978-1492078005", "Fundamentals of Software Architecture", false),
                new Books(1020, "978-0134685992", "Building Java Applications", false)
        };

        // _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_

        do {
            System.out.println();
            System.out.println("Show Available Books (a)");
            System.out.println("Show Checked Out Books (c)");
            System.out.println("Exit (e)");
            System.out.println();
            System.out.print("Option: ");
            input = scanner.nextLine();

            switch (input) {
                case "a" -> {
                    for (Books book : books) {
                        if (!book.isCheckedOut) {
                            System.out.println();
                            System.out.println(book.getId());
                            System.out.println(book.getIsbn());
                            System.out.println(book.getTitle());
                            System.out.println();
                        }
                    }

                    System.out.println("Check Out? y/n: ");
                    inputYN = scanner.nextLine();

                    switch (inputYN) {
                        case "y" -> {
                            int option;
                            System.out.print("What's your name?: ");
                            name = scanner.nextLine();
                            System.out.print("What book would you like? (1 - 20): ");
                            option = scanner.nextInt();
                            scanner.nextLine();
                            System.out.println();
                            option -= 1;

                            books[option].checkOut(name);

                        }
                        case "n" -> {
                            continue;
                        }
                    }
                }


                case "c" -> {
                    for (Books book : books) {
                        if (book.isCheckedOut) {
                            System.out.println();
                            System.out.println(book.getCheckedOutTo());
                            System.out.println(book.getId());
                            System.out.println(book.getIsbn());
                            System.out.println(book.getTitle());
                            System.out.println();
                        }
                    }

                    System.out.print("Would you like to check in? (y/n): ");
                    String option1 = scanner.nextLine();

                    switch (option1) {
                        case "y" -> {
                            System.out.print("Enter the Book ID: ");
                            int bookId = scanner.nextInt();
                            scanner.nextLine();

                            boolean found = false;

                            for (Books book : books) {
                                if (book.getId() == bookId && book.isCheckedOut) {
                                    book.checkin();
                                    System.out.println("Book successfully checked in!");
                                    found = true;
                                    break;

                                }

                            }


                        }

                        // _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_

                    }
                }
            }
        } while (!"e".equals(input)) ; // Keep looping until the user picks the Exit option

        scanner.close();
    }
}

