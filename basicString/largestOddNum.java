// Given a string s, representing a large integer, the task is to return the largest-valued odd integer (as a string) that is a substring of the given string s.

// The number returned should not have leading zero's. But the given input string may have leading zero. (If no odd number is found, then return empty string.)
package basicString;

public class largestOddNum {
    public static String largestOddNumber(String s){
        int right = s.length()-1;
        int lastindex = -1;
        for(int i=right;i>=0;i--){
            int digit = s.charAt(i) - '0';
            if(digit % 2 != 0){
                lastindex = i;
                break;
            }
        }
        String result = "";
        if(lastindex == -1)
            return result;
        result = s.substring(0,lastindex+1);
        int start = 0;

        while (start < result.length() && result.charAt(start) == '0') {
            start++;
        }
        result = result.substring(start);
        return result;
    }
    public static void main(String[] args) {
        String result = largestOddNumber("2357");
        System.out.println(result);
    }
    
}
