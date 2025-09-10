class A{
    void sum(){
        System.out.println("adding two nums");
    }
}
class B {
    void sum(int a,int b){
        System.out.println(a+b);
    }
}
class Animal{
    void sound(){
        System.out.println("animal makes a sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("dog barks");
    }
}
public class MethodOver {
    public static void main(String[] args) {
        Animal aa=new Animal();
        Animal bb=new Dog();
        bb.sound();
        
       
        
    }
    
}
