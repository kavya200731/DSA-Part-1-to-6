import java.util.Scanner;

public class PrintNTo1Recursively {
    private static void printDescending(int n) {
        if (n < 1) {
            return;
        }

        System.out.print(n + " ");
        printDescending(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("N must be non-negative");
        } else {
            printDescending(n);
        }

        sc.close();
    }
}
