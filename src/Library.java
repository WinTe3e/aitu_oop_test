import java.util.ArrayList;

public class Library {

    private ArrayList<Book> book_arr = new ArrayList<>();

    public void addBook(Book book) {
        this.book_arr.add(book);
    }
    public void upload_library(Book book){
        this.book_arr.add(book);
    }

    public void getBook_arr() {
        for (Book book : book_arr) {
            System.out.println("Id: " + book.getId() + ", Title: " + book.getTitle());
        }
    }
}
