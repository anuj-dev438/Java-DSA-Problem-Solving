import java.util.Scanner;

public class Array1 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] x = new int[7];

        // Input
        for (int i = 0; i < 7; i++) {
            x[i] = sc.nextInt();
        }

        // Print
        for (int i = 0; i < 7; i++) {
            System.out.print(2*x[i] + " ");
        }
    }
}