package system_desing.exercise_1;

public class Library {
    protected String libraryName;
    private Book[] books;
    private int count;

    public Library(String libraryName, int size){
        this.libraryName=libraryName;
        this.books = new Book[size];
        this.count=0;
    }


    public void addBook(Book book){
        if(count<books.length){
            books[count]=book;
            count++;
        }else{
            System.out.println("Library is full!");
        }
    }

    public void showBooks() {
        System.out.println("Library name is "+libraryName);
        for (int i = 0; i < count; i++) {
            System.out.println("Book Title is '"+books[i].getTitle()+"'"+". Book author is "+books[i].getAuthor()+
                    ". Book's price is "+books[i].getPrice()+". Your book is under number "+(i+1)+".");
        }
        System.out.println();
    }
}
