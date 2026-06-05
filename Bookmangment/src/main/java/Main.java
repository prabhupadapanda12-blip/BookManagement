import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BookDAO dao = new BookDAO();

        while(true) {

            System.out.println("\n1.Add Book");
            System.out.println("2.View Books");
            System.out.println("3.Delete Book");
            System.out.println("4.Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    dao.addBook(
                        new Book(title, author, price)
                    );

                    break;

                case 2:
                    dao.viewBooks();
                    break;

                case 3:

                    System.out.print(
                        "Enter Book ID: ");

                    int id = sc.nextInt();

                    dao.deleteBook(id);

                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println(
                        "Invalid Choice");
            }
        }
    }
}
