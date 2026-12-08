
import java.util.Scanner;

public class PowersOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int power = 1;

        while (power <= n) {
            System.out.print(power + " ");
            power = power * 2;
        }

        sc.close();
    }
}
