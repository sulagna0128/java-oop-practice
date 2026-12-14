import java.util.LinkedHashMap;
import java.util.Map;

public class LibraryManagement {
    record Member(int id, String name) {}

    static class Book {
        private final int id;
        private final String title;
        private Member borrower;
        Book(int id, String title) { this.id = id; this.title = title; }
    }

    static class Library {
        private final Map<Integer, Book> books = new LinkedHashMap<>();
        boolean add(Book book) { return books.putIfAbsent(book.id, book) == null; }

        boolean borrow(int bookId, Member member) {
            Book book = books.get(bookId);
            if (book == null || book.borrower != null || member == null) return false;
            book.borrower = member;
            return true;
        }

        boolean returnBook(int bookId, Member member) {
            Book book = books.get(bookId);
            if (book == null || book.borrower == null || member == null
                    || book.borrower.id() != member.id()) return false;
            book.borrower = null;
            return true;
        }

        void display() {
            for (Book book : books.values()) {
                System.out.println(book.title + " | " + (book.borrower == null
                    ? "Available" : "Borrowed by " + book.borrower.name()));
            }
        }
    }

    public static void main(String[] args) {
        Library library = new Library();
        library.add(new Book(1, "Effective Java"));
        library.add(new Book(2, "Clean Code"));
        Member member = new Member(101, "Diya");
        Member other = new Member(102, "Kabir");
        System.out.println("Borrowed: " + library.borrow(1, member));
        System.out.println("Duplicate borrow: " + library.borrow(1, other));
        library.display();
        System.out.println("Wrong member return: " + library.returnBook(1, other));
        System.out.println("Returned: " + library.returnBook(1, member));
        library.display();
    }
}
