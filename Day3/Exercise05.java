class Book{
    String title, author;
    float price;
    
    Book(String title, String author, float price){
        this.title=title;
        this.author=author;
        this.price=price;
    }

    void display(){
        System.out.println("Title: "+ title);
        System.out.println("Author: "+ author);
        System.out.println("Price: "+ price);
        
    }
}

public class Exercise05 {
    public static void main(String[] args) {
        Book b1 = new Book("Wings of fire","Dr. APJ Abdul Kalam", 1000);
        b1.display();
    }
}
