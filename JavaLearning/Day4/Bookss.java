package Day4;

public class Bookss {
    public static void main(String[] args) {
        Book b1 = new Book("Money Follows", "Kavi Kishan", 500.0);
        Book b2 = new Book("Paisaan", "Ravi Kishan", 450.0);

        b1.displayDetails();
        b2.displayDetails();
    }
}
    class Book{
        String bookName;
        String authorName; 
        double Price;

        Book(String bookName,String authorName,double Price){
            this.bookName=bookName;
            this.authorName= authorName;
            this.Price= Price;
        }
        void displayDetails(){
            System.out.println("Book Name: " + bookName +"| Author Name: " + authorName + "| Price: " + Price);
        }
    }