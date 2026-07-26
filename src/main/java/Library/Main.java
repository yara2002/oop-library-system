package Library;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Library library = new Library();

        int choice = 0;

        do {

            try {

                System.out.println("\n===== Library Lending System =====");
                System.out.println("1. Add Item");
                System.out.println("2. Add Member");
                System.out.println("3. Borrow Item");
                System.out.println("4. Return Item");
                System.out.println("5. List Catalog");
                System.out.println("6. Report");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                    case 1:

                        System.out.println("1. Book");
                        System.out.println("2. Magazine");
                        System.out.println("3. DVD");
                        System.out.print("Choose item type: ");

                        int type = input.nextInt();
                        input.nextLine();

                        System.out.print("Title: ");
                        String title = input.nextLine();

                        switch (type) {

                            case 1:

                                System.out.print("Author: ");
                                String author = input.nextLine();

                                System.out.print("Pages: ");
                                int pages = input.nextInt();
                                input.nextLine();

                                library.addItem(new Book(title, author, pages));
                                break;

                            case 2:

                                System.out.print("Issue Number: ");
                                int issueNumber = input.nextInt();
                                input.nextLine();

                                library.addItem(new Magazine(title, issueNumber));
                                break;

                            case 3:

                                System.out.print("Runtime Minutes: ");
                                int runtime = input.nextInt();
                                input.nextLine();

                                library.addItem(new DVD(title, runtime));
                                break;

                            default:
                                System.out.println("Invalid item type.");
                        }

                        break;

                    case 2:

                        System.out.print("Member ID: ");
                        String memberId = input.nextLine();

                        System.out.print("Name: ");
                        String name = input.nextLine();

                        System.out.print("Max Allowed: ");
                        int maxAllowed = input.nextInt();
                        input.nextLine();

                        library.addMember(new Member(memberId, name, maxAllowed));

                        break;

                    case 3:

                        System.out.print("Member ID: ");
                        memberId = input.nextLine();

                        System.out.print("Item ID: ");
                        String itemId = input.nextLine();

                        try {
                            library.borrowItem(memberId, itemId);
                        } catch (LibraryException e) {
                            System.out.println(e.getMessage());
                        }

                        break;

                    case 4:

                        System.out.print("Member ID: ");
                        memberId = input.nextLine();

                        System.out.print("Item ID: ");
                        itemId = input.nextLine();

                        try {
                            library.returnItem(memberId, itemId);
                        } catch (LibraryException e) {
                            System.out.println(e.getMessage());
                        }

                        break;

                    case 5:

                        library.listCatalog();
                        break;

                    case 6:

                        library.printReport();
                        break;

                    case 7:

                        System.out.println("Good Bye");
                        break;

                    default:

                        System.out.println("Invalid choice.");
                }

            } catch (InputMismatchException e) {

                System.out.println("Please enter a valid number.");
                input.nextLine();

            } catch (IllegalArgumentException e) {

                System.out.println(e.getMessage());

            }

        } while (choice != 7);

        input.close();
    }
}