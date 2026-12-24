package workshop5;
import java.util.ArrayList;
import java.util.List;

class Book {
    String name;

    Book(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Book: " + name);
    }
}

class Library {
    private List<Book> books;

    Library(List<Book> books) {
        this.books = books;
    }

    void displayBooks() {
        for (Book book : books) {
            book.display();
        }
    }
}

public class Task11 {
    public static void main(String[] args) {

        Book b1 = new Book("Java Programming");
        Book b2 = new Book("Python Basics");

        List<Book> bookList = new ArrayList<>();
        bookList.add(b1);
        bookList.add(b2);

        Library library = new Library(bookList);

        library.displayBooks();

        library = null;

        System.out.println("Library is removed.");

        // Books still exist independently
        b1.display();
        b2.display();
    }
}

