import java.util.*;

public class Linkedhash {
    public static void main(String args[]){
        HashSet<String> cities=new HashSet<>();
        cities.add("haldwani");
        cities.add("mumbai");
        cities.add("delhi");
        cities.add("noida");
        System.out.println(cities);

        LinkedHashSet<String> lhs=new LinkedHashSet<>();
        lhs.add("haldwani");
        lhs.add("mumbai");
        lhs.add("delhi");
        lhs.add("noida");
        System.out.println(lhs);



         
    }
 
    
}
