import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println(" Library Book Management System");
            System.out.println("1. Add a Book");
            System.out.println("2. View All Books");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();
                    Book book = new Book(title, author, isbn);
                    library.addBook(book);
                    System.out.println(" Book added successfully.");
                    break;

                case 2:
                    System.out.println(" List of All Books:");
                    library.viewAllBooks();
                    break;

                case 3:
                    System.out.println(" Exiting... Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
    }
}
