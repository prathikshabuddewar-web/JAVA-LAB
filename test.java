class Book {
    String title;
    String author;
    int price;

    // Default Constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0;
    }

    // Parameterized Constructor
    Book(String t, String a, int p) {
        title = t;
        author = a;
        price = p;
    }

    // Overloaded Constructor
    Book(String t, String a) {
        title = t;
        author = a;
        price = 500;
    }

    // Display Method
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println();
    }
}

// Driver Class
public class test {
    public static void main(String[] args) {

        Book b1 = new Book();
        Book b2 = new Book("Java", "James", 600);
        Book b3 = new Book("Python", "Guido");

        b1.display();
        b2.display();
        b3.display();
    }
}