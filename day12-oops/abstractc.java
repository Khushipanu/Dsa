import java.util.*;

public class abstractc {
    public static void main(String args[]){
        Horse h1=new Horse();
        h1.eats();
        h1.walk();
        System.out.println(h1.color);

        Chicken c1=new Chicken();
        c1.eats();
        c1.walk();
    }

    
}

//main class
//objects of abstract classes cannot be made
 abstract class Animal{
    String color;
    Animal(){
        color="brown";
    }
    void eats(){
        System.out.println("this animal easts food");

    }
    abstract void walk();    
    //walk ki representation depend kregi Horse hai to horse pr and chicken hai to chicken pr <> Depending on different objects
    //pr depend kregi...Animal pr depend nahi kregi
    //ek walk naam ka function hai jo hr class ke andr hai jiska return type hai void and has no parameters                            
}

//derived class
class Horse extends Animal{ 
    void changeColor(){
        color="darkBrown";
    }                   
    void walk(){
        System.out.println("walks on four legs");
    }
}
//derived class
class Chicken extends Animal{
    void walk(){
        System.out.println("walks on two legs");
    }
}

