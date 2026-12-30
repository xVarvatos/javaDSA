// Given an integer n, print the following pattern for any value of N.
// Example for N = 5:
// A
// A B
// A B C
// A B C D
// A B C D E

package patterns;

public class pattern14 {
    public static void pattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print((char) ('A' + j));
                if (j < i) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        pattern(5);
    }
}
