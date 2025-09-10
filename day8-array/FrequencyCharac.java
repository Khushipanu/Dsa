import java.util.*;
public class FrequencyCharac {
    public static void frequencyTimes(String s1){
       HashMap<Character,Integer> mp=new HashMap<>();
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            mp.put(ch,mp.getOrDefault(ch,0)+1);
        }
        for(Character x:mp.keySet()){
            System.out.println(x  +" => appears " +mp.get(x)+ "times");

        }
    }
    public static void main(String[] args) {
        String s1="hello";
        frequencyTimes(s1);

    }
    
}
