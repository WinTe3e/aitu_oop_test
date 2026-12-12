import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {



    public static void main(String[] args) {
//        System.out.println("Hello world!");
//
//        Book myBook = new Book();
//
//        myBook.setTitle("title 2");
//
//        System.out.println(myBook.getTitle());

        //task 1


        Scanner scan = new Scanner(System.in);
        Random rand = new Random();
//        ArrayList<Integer> arr = new ArrayList<>();


//        int[] arr = new int[5];

//        for (int i = 0; i < 5; i++) {
//            arr[i] = rand.nextInt(0, 100);
//        }
//
//        for (int n: arr) {
//            System.out.print(n + " ");
//        }
//        System.out.println();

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

    }
}