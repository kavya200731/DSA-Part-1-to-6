import java.util.Scanner;

public class NumberSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        long square = (long) number * number;
        System.out.println("Number = " + number);
        System.out.println("Square = " + square);

        sc.close();
    }
}
