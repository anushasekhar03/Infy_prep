package Strings;

import java.util.HashMap;

public class anagram {

    public static void main(String[] args) {

        String str1 = "anagram";
        String str2 = "nagafram";

        boolean res = anagram(str1, str2);

        System.out.println(res);
    }

    public static boolean anagram(String str1, String str2){

        HashMap<Character,Integer> map = new HashMap<>();

        // length check
        if(str1.length() != str2.length()){
            return false;
        }

        // store frequency of first string
        for(int i=0;i<str1.length();i++){

            char ch = str1.charAt(i);

            map.put(ch, map.getOrDefault(ch,0)+1);
        }

        // reduce frequency using second string
        for(int i=0;i<str2.length();i++){

            char ch = str2.charAt(i);

            if(!map.containsKey(ch)){
                return false;
            }

            map.put(ch, map.get(ch)-1);

            if(map.get(ch) == 0){
                map.remove(ch);
            }
        }

        return map.isEmpty();
    }
}