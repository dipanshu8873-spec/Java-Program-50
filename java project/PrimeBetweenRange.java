import java.util.Scanner;

public class PrimeBetweenRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the starting number (n): ");
        int n = sc.nextInt();

        System.out.print("Enter the ending number (k): ");
        int k = sc.nextInt();

        System.out.println("Prime numbers between " + n + " and " + k + " are:");

        for (int i = n; i <= k; i++) {
            int count = 0;

            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.print(i + " ");
            }
        }
    }
}
