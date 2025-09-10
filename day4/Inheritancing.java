class Animal{
    void eat(){
        System.out.print("animal eats");
    }  
}
class Dog extends Animal{
    void bark(){
        System.out.println("he barks");
    }
}
class Puppy extends Dog{
    void pup(){
        System.out.println("dog child");
    }
}
public class Inheritancing {
    public static void main(String[] args) {
        Animal aa=new Animal();
        Dog dd=new Dog();
        Puppy pp=new Puppy();
        dd.eat();
        System.out.println();
        dd.bark();
        System.out.println();
        pp.bark();
        
    }
    
}
