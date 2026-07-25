import java.util.*;

class Book {
    int id;
    String title, author;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    void show() {
        System.out.println(id + "  " + title + "  by " + author);
    }
}

public class LibraryHashMap {
    public static void main(String[] args) {

        HashMap<Integer, Book> library = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Add  2.Search  3.Display All  4.Exit");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    library.put(id, new Book(id, title, author));
                    System.out.println("Book Added!");
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    int bid = sc.nextInt();

                    if (library.containsKey(bid))
                        library.get(bid).show();
                    else
                        System.out.println("Book Not Found!");
                    break;

                case 3:
                    for (Book b : library.values()) b.show();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
