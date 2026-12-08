import java.util.Scanner;

public class CopyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Array size must be non-negative");
            sc.close();
            return;
        }

        int[] source = new int[n];
        int[] copy = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            source[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            copy[i] = source[i];
        }

        System.out.println("Copied array:");
        for (int value : copy) {
            System.out.print(value + " ");
        }

        sc.close();
    }
}
