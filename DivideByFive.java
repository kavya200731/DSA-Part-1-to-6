
import java.util.Scanner;

public class DivideByFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());

        int count = 0;

        while (n > 0) {
            n = n / 5;
            count++;
        }

        System.out.println("Number of divisions: " + count);

        sc.close();
    }
}
