// Given an integer n, print the following pattern for any value of N.
// Example for N = 5:
// ABCDE
// ABCD
// ABC
// AB
// A

package patterns;

public class pattern15 {
    public static void pattern(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print((char) ('A' + j));
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        pattern(5);
    }
}
