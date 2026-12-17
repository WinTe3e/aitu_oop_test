import java.time.LocalDateTime;
import java.util.Random;

public class Book{
    Random rand = new Random();
    private int id = rand.nextInt(10000);
    private String title;
    private boolean Is_available;
    private String loan_time = "not loaned";



    public void loanBook(){
        if(Is_available == true){
            loan_time = LocalDateTime.now().getHour() + ":" + LocalDateTime.now().getMinute() + ":" + LocalDateTime.now().getSecond();
            Is_available = false;
            System.out.print("Book '" + this.title +  "' successfully loaned!   ");
            System.out.println(loan_time);
        }else{
            System.out.println("Book already loaned, use return_book()");
        }
    }
    public void return_book(){
        Is_available = true;
        this.loan_time = "not loaned";
    }

    public void getLoan_time() {
        System.out.println(loan_time);
    }

    public void setBook(boolean is_available, String title ){
        this.title = title;
        Is_available = is_available;

    }
    public Book getBook(){
        return this;
    }

    public void setTitle(String title) {
        this.title = title;
    }

//    public void ToggleIs_available(boolean is_available) {
//        if (is_available == true){
//            Is_available = false;
//        }else {
//            Is_available = is_available;
//        }
//
//    }

    public String getTitle() {
        return title;
    }

    public int getId() {
        return id;
    }

}
