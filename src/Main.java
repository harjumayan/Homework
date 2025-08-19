import system_desing.exercise_1.Book;
import system_desing.exercise_1.Library;


public class Main {
    public static void main(String[] args) {
//        Exercise 1
        Library library1 = new Library("University Library",20);
        Book b1 = new Book("Start with why", "Simon Sinek",6000);
        Book b2 = new Book("The Alchemist", "Paulo Coelho", 7500);
        Book b3 = new Book("To Kill a Mockingbird", "Harper Lee", 9000);
        Book b4 = new Book("Sapiens", "Yuval Noah Harari", 15450);
        Book b5 = new Book("Clean Code", "Robert C. Martin", 25000);
        library1.addBook(b1);
        library1.addBook(b2);
        library1.addBook(b3);
        library1.showBooks();

        Library library2 = new Library("City Library",100);
        library2.addBook(b3);
        library2.addBook(b4);
        library2.addBook(b5);
        library2.showBooks();

//        Exercise 2


    }
}