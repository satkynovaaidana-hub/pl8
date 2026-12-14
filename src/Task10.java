import java.util.Scanner;

class Book {
    String title;
    String author;
    int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return title + " " + author + " " + year;
    }
}

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            int lastSpace = line.lastIndexOf(' ');
            int year = Integer.parseInt(line.substring(lastSpace + 1));
            String rest = line.substring(0, lastSpace);

            int secondLastSpace = rest.lastIndexOf(' ');
            String author = rest.substring(secondLastSpace + 1);
            String title = rest.substring(0, secondLastSpace);

            books[i] = new Book(title, author, year);
        }

        for (Book book : books) {
            if (book.year > 2000) {
                System.out.println(book);
            }
        }
        sc.close();
    }
}