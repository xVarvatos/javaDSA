// Given an integer n, print the following pattern for any value of N.
// Example for N = 5:
// 1        1
// 12      21
// 123    321
// 1234  4321
// 1234554321

package patterns;

public class pattern12 {
    public static void pattern(int n) {
        for (int i = 1; i <= n; i++) {

            // Left numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }

            // Spaces
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // Right numbers
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        pattern(5);
    }
}
