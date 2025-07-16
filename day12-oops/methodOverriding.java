import java.util.*;
class A{
    void name(){
        System.out.println("printing name");
    }

}

class B extends A{
    void name(){
        System.out.println("derived class name is khushi");
    }
}

public class methodOverriding {
    public static void main(String args[]){
        B aa=new B();
        aa.name();

    }
    
}
