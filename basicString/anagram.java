// Given two strings s and t, return true if t is an anagram of s, and false otherwise.
// An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase, 
// typically using all the original letters exactly once.
package basicString;

import java.util.Arrays;

public class anagram {
    //Sorting method
    public static boolean validAnagram(String s, String t){
        if(s.length() != t.length()) return false;
        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }
    //Hashing frequency count method
    public static boolean validAnagramHashing(String s, String t){
        if(s.length() != t.length()) return false;
        int[] freq = new int[26];
        for(int i = 0; i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        for(int i = 0; i<t.length();i++){
            freq[t.charAt(i)-'a']--;
        }
        for(int i = 0; i<freq.length; i++){
            if(freq[i] != 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        String s = "lent";
        String t = "listen";
        boolean result = validAnagram(s,t);
        System.out.println(result);
        boolean result2 = validAnagramHashing(s,t);
        System.out.println(result2);

    }
    
}
