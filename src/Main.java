import java.awt.image.RasterFormatException;
import java.lang.reflect.Array;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {



    public static void main(String[] args) throws InterruptedException {
//        System.out.println("Hello world!");
//        Book myBook = new Book();
//        myBook.setTitle("title 2");
//        System.out.println(myBook.getTitle());

        Scanner scan = new Scanner(System.in);

        //task 1 bubble_sort
        int[] arr = {2,15,6,8,9};

        for (int i = 1; i < arr.length; i++) {
            if (arr[i-1] > arr[i]){
                int a = arr[i-1];
                arr[i-1]= arr[i];
                arr[i] = a;
            }
        }

        for (int n: arr) {
            System.out.print(n + " ");
        }

        //17.12.26
        Library lib = new Library();

        Book book = new Book();
        book.setBook(true, "Title1");

        //проверка на запись времени аренды
        book.loanBook();
        Thread.sleep(1000);
        book.return_book();
        book.getLoan_time();
        //
        Book book1 = new Book();
        book1.setBook(true, "title 2");
        Book book2 = new Book();
        book2.setBook(true, "title 3");

        // добавление в библиотеку
        lib.upload_library(book);
        lib.upload_library(book1);
        lib.upload_library(book2);

        lib.getBook_arr();











    }
}