// Given an input string as an array of characters, write a function that reverses the string.
package recursion;

import java.util.ArrayList;

public class reverseString {
    public static ArrayList<Character> reverseString(ArrayList<Character> s){
        int left = 0;
        int right = s.size()-1;
        while(left<right){
            char temp = s.get(left);
            s.set(left, s.get(right));
            s.set(right, temp);
            left++;
            right--;

        }
        return s;
    }
    public static void main(String[] args) {
        ArrayList<Character> s = new ArrayList<>();
        s.add('h');
        s.add('e');
        s.add('l');
        s.add('l');
        s.add('o');
        ArrayList<Character> result = reverseString(s);
        System.out.println(result);

    }
    
}
