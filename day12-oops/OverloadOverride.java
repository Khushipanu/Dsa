class Calculator{
    //functon overloading
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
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

public class OverloadOverride {
    public static void main(String[] args) {
        //function overloading
        Calculator cc=new Calculator();
        System.out.println("first"+cc.add(10,20));
        System.out.println("second"+cc.add(10,20,30));
    
        //function override
        Animal aa=new Animal();
        Dog bb=new Dog();
        aa.sound();
        bb.sound();

    }
    
}
