public class BookTest {
    public static void main(String[] args) {
        Book b1 = new Book("Java", "James", "B101", "Programming", 3);
        Book b2 = new Book("Math", "Alice", "B102", "Textbook", 5);

        b1.showDetails();
        b2.showDetails();

        b1.addBookCopy(2);
        b1.showDetails();

        Book.totalNumberOfUniqueBooks();
    }
}

 class Book {
    String bookName;
    String bookAuthor;
    String bookId;
    String bookType;
    int bookCopy;

    static int uniqueBookCounter = 0;

    Book() {
        uniqueBookCounter++;
    }

    Book(String name, String author, String id, String type, int copy) {
        bookName = name;
        bookAuthor = author;
        bookId = id;
        bookType = type;
        bookCopy = copy;
        uniqueBookCounter++;
    }

    void addBookCopy(int x) {
        bookCopy += x;
    }

    void showDetails() {
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + bookAuthor);
        System.out.println("ID: " + bookId);
        System.out.println("Type: " + bookType);
        System.out.println("Copies: " + bookCopy);
        System.out.println();
    }

    static void totalNumberOfUniqueBooks() {
        System.out.println("Total Unique Books: " + uniqueBookCounter);
    }
}
