package Array_Algorithms;

import java.util.Arrays;
import java.util.HashMap;

public class IsAnagram {
    public static void main(String[] args){
        String s1 = "geeks";
        String s2 = "eekgs";

        System.out.println(isAnagram(s1,s2));
        System.out.println(isAnagramByHashmap(s1,s2));
    }

//    Convert to char Array, sort both and compare
//    if equals they are anagram otherwise false
        public static boolean isAnagram(String s1,String s2){
            if(s1.length() != s2.length()) return false;
            char[] s3 = s2.toCharArray();
            Arrays.sort(s3);

            char[] s4 = s1.toCharArray();
            Arrays.sort(s4);
            return Arrays.equals(s3,s4);
        }

//        is Anagram by HashMap
public static boolean isAnagramByHashmap(String s1,String s2){
    HashMap<Character,Integer>freq = new HashMap<>();

    for(char x:s1.toCharArray()){
        freq.put(x,freq.getOrDefault(x,0)+1);
    }

    for(char x:s2.toCharArray()){
        if(!freq.containsKey(x)) return false;

        freq.put(x,freq.get(x)-1);

        if(freq.get(x) < 0) return false;
    }

    return true;
}

}
