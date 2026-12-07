// Write a function to find the longest common prefix string amongst an array of strings.

// If there is no common prefix, return an empty string "".
package basicString;

public class longestCommonPrefix {
    public static String longestCommonPrefix(String[] s){
        String first = s[0];
        int minLength = first.length();
        for(int i = 1; i< s.length; i++){
            int length = (s[i].length());
            if(length < minLength){
                minLength = length;
            }
        }
        for(int i = 0; i< minLength; i++){
            for(int j = 0; j< s.length; j++){
                if(s[j].charAt(i) != first.charAt(i))
                    return first.substring(0,i);
            }
        }
        return first.substring(0, minLength);
    }
    public static void main(String[] args) {
        String[] arr = {"flower","flow","fly","flight"};
        String result = longestCommonPrefix(arr);
        System.out.println(result);

        
    }
    
}
