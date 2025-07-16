import java.util.*;

class Father{
    void name(){
        System.out.println("surname is panu");
    }
}
class Kid extends Father{
    void play(){
        System.out.println("can play volleyball");
    }
}
public class singlelevelInheritance {
    public static void main(String args[]){
        Kid k1 = new Kid();
        k1.name();
    }

    
}
