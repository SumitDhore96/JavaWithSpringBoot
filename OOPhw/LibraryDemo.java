class Book {
    private int id;
    private String title, author;
    private boolean available = true;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    void issueBook() {
        if (available) {
            available = false;
            System.out.println("Issued");
        } else
            System.out.println("Already issued");
    }

    void returnBook() {
        if (!available) {
            available = true;
            System.out.println("Returned");
        } else
            System.out.println("Was not issued");
    }

    void display() {
        System.out.println(id + " " + title + " by " + author + " Available: " + available);
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        Book b = new Book(101, "Java Programming", "James Gosling");
        b.display();
        b.issueBook();
        b.issueBook();
        b.returnBook();
        b.display();
    }
}