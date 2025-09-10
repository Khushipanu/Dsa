public class InheritanceMe {
    public static void main(String[] args) {
        System.out.println("single inheritance");
        Dog dd=new Dog();
        dd.eat();
        dd.barks();

        System.out.println("multilevel inheritance");
        Puppy pp=new Puppy();
        pp.eat();
        pp.barks();
        pp.weep();

        System.out.println("hierarchical inheritance");
        Cat cc=new Cat();
        cc.eat();
        cc.meow();
    }
 
}
class Animal{
    void eat(){
        System.out.println("animal eats food");
    }
}
class Dog extends Animal{    //single inheritance
    void barks(){
        System.out.println("dog barks");
    }
}
class Puppy extends Dog{
    void weep(){
        System.out.println("puppy weeps");
    }
}
class Cat extends Animal{
    void meow(){
        System.out.println("cat meows");
    }
}
