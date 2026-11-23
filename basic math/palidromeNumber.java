// Question:You are given an integer n. You need to check whether the number is a 
// palindrome number or not. Return true if it's a palindrome number, otherwise return false.
// A palindrome number is a number which reads the same both left to right and right to left.

class palidromeNumber{
    public static boolean isPalindrome(int n){
        int leftAns= left(n);
        int rightAns = right(n);

        return leftAns == rightAns;

    }
    public static int left(int n){
        return n;
        
    }
    public static int right(int n){
        int reverse = 0;
        while(n>0){
            int digit = n%10;
            reverse = reverse * 10 + digit;
            n = n/10;
        }
        return reverse;

    }
    public static void main(String[] args) {
        int n = 121;
        boolean result1 = isPalindrome(n);
        System.out.println(result1);

        int m = 123;
        boolean result2 = isPalindrome(m);
        System.out.println(result2);
        
        
    }
}
