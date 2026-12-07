// You are given a string s. Return true if the string is palindrome, otherwise false.

// A string is called palindrome if it reads the same forward and backward.
package basicString;

public class palindrome {
    public static boolean palindromeCheck(String s){
        int left = 0;
        int right = s.length()-1;
        while(left<right){
            if(s.charAt(left) != s.charAt(right))
                return  false;
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args) {
        boolean result = palindromeCheck("wowowow");
        System.out.println(result);
        
    }
    
}
