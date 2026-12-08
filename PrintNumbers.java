import java.util.Scanner;

public class PrintNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("N must be non-negative");
        } else {
            for (int i = 1; i <= n; i++) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
