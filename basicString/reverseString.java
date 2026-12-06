// Given a string, the task is to reverse it. The string is represented by an array of characters s.

// Perform the reversal in place with O(1) extra memory.

// Note: no need to return anything, modify the given list.

package basicString;
import java.util.ArrayList;
import java.util.List;

public class reverseString {
    public static void reverseString(List<Character> s) {
        int left = 0;
        int right = s.size()-1;
        while(left < right){
            char temp = s.get(left)
;            s.set(left, s.get(right));
             s.set(right, temp);
             left++;
             right--;
        }
        System.out.println(s);

        
    }
    public static void main(String[] args) {
        List<Character> s = new ArrayList<>();
        s.add('h');
        s.add('e');
        s.add('l');
        s.add('l');
        s.add('o');

        reverseString(s);
        
    }
    
}
