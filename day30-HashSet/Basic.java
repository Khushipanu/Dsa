import java.util.*;
public class Basic{
    public static void main(String args[]){
        //unordered
        HashSet<Integer> set=new HashSet<>();
        set.add(1);
        set.add(3);
        set.add(16);
        set.add(16);
        set.remove(16);
        System.out.println(set);
        if(set.contains(16)){
            System.out.println("Happy bday dumbb");
        }
        Iterator<Integer> it=set.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
        for(Integer i:set){
            System.out.println(i);

        }

        //next One
        HashSet<String> cities=new HashSet<>();
        cities.add("haldwani");
        cities.add("mumbai");
        cities.add("delhi");
        cities.add("noida");
        Iterator<String> itt=cities.iterator();
        while(itt.hasNext()){
            System.out.println(itt.next());
        }


    }
}