// Given two strings s and goal, return true if and only if s can become goal after some number of shifts on s.
// A shift on s consists of moving the leftmost character of s to the rightmost position.
// For example, if s = "abcde", then it will be "bcdea" after one shift.
package basicString;

public class rotateString {
    public static boolean rotateString(String s, String goal){
        if(s.length() != goal.length()) return false;
        String combined = s+s;
        return combined.contains(goal);
    }
    public static void main(String[] args) {
        String s = "yash";
        String goal = "ashy";
        boolean result = rotateString(s, goal);
        System.out.println(result);
        

        
    }
    
}
