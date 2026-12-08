import java.util.Scanner;

public class GenerateAndPrintMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("N must be non-negative");
            sc.close();
            return;
        }

        int[][] matrix = new int[n][n];
        int value = 1;

        for (int row = 0; row < n; row++) {
            for (int column = 0; column < n; column++) {
                matrix[row][column] = value++;
            }
        }

        System.out.println("Matrix:");
        for (int row = 0; row < n; row++) {
            for (int column = 0; column < n; column++) {
                System.out.print(matrix[row][column] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
