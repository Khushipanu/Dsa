import java.util.*;
//some issue
public class FindItenary {
     public static String getStart(HashMap<String,String> mp ){
        HashMap<String,String> revmp=new HashMap<>();
        for(String key:mp.keySet()){
            revmp.put(mp.get(key),key);
        }
        for(String key:mp.keySet()){
            if(!revmp.containsKey(key)){
                return key;
            }
        }
        return null;    
    }
    public static void main(String args[]){
        HashMap<String,String> mp=new HashMap<>();
        mp.put("chennai","Bengaluru");
        mp.put("Mumbai","Delhi");
        mp.put("Goa","Chennai");
        mp.put("Delhi","Goa");

        String start=getStart(mp);
        System.out.print(start);
        for(String key:mp.keySet()){
            System.out.print("-->" +mp.get(start));
            start=mp.get(start);

        }
        System.out.println();
       


    }
    
    
}
