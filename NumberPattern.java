
import java.util.Scanner;

public class NumberPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= 9; j++) {
                System.out.print((j - 1) % 3 + 1 + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
