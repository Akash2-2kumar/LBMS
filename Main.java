import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Books> book = new ArrayList<>();
        System.out.println("Welcome To Library Mangement System");
        System.out.println("Please Choose From The Following Option");
        System.out.println("To Create New Book Press 1");
        System.out.println("To Delete A Book From Library");
        System.out.println("If You Want To Reduce The Quantity Of A Certain Book");
        Scanner take = new Scanner(System.in);
        int a = take.nextInt();
    }
}
