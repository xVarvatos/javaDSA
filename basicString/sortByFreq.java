package basicString;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class sortByFreq {
    public static List<Character> frequencySort(String s){
        int[] freq = new int[26];
        for(int i = 0; i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        List<Character> chars = new ArrayList<>();
        for(int i = 0; i<freq.length;i++){
            if(freq[i]>0){
                char ch = (char)(i+'a');
                chars.add(ch);
            }
        }
        for(int i = 0; i < chars.size(); i++){
            for(int j = 0; j < chars.size()-i-1; j++){
            // Compare adjacent elements
            char a = chars.get(j);
            char b = chars.get(j+1);
            if(freq[a-'a']<freq[b-'a'] || (freq[a-'a']==freq[b-'a']&& a>b)){
                // Swap if needed
                char temp = a;
                a= b;
                b = temp;
                chars.set(j,a);
                chars.set(j+1, b);
            }

            
    }
}
        
        return chars;
    }
    public static void main(String[] args) {
        List<Character> result = frequencySort("tree");
        System.out.println(result);
        
    }
    
}
