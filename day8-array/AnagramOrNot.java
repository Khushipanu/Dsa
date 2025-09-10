import java.util.*;
public class AnagramOrNot {
    public static boolean checkIfAnagram(String s1,String s2){
        if(s1.length()!=s2.length()){
            return false;
        }
        HashMap<Character,Integer> mp=new HashMap<>();
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
             mp.put(ch,mp.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<s2.length();i++){
            char ch=s2.charAt(i);
            if(mp.containsKey(ch)){
                mp.put(ch,mp.get(ch)-1);
            }
        }
        for(Character x:mp.keySet()){
            if(mp.get(x)!=0){
                return false;

            }

        }
        return true;
    }
    public static void main(String args[]){
        String s1="abacd";
        String s2="abcda";
        System.out.println(checkIfAnagram(s1,s2));



    }
    
}
