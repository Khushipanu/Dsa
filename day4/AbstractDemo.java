// Abstract class
abstract class Animal {
   
    
    abstract void sound();

    // normal method
    void sleep() {
        System.out.println("This animal is sleeping...");
    }
}

// Subclass Dog extends Animal
class Dog extends Animal {
    // overriding abstract method
    void sound() {
        System.out.println("Dog barks: Woof Woof!");
    }
}

// Subclass Cat extends Animal
class Cat extends Animal {
    // overriding abstract method
    void sound() {
        System.out.println("Cat meows: Meow Meow!");
    }
}

// Main class
public class AbstractDemo {
    public static void main(String[] args) {
        Animal d = new Dog();  // reference of abstract class, object of Dog
        d.sound();
        d.sleep();

        Animal c = new Cat();
        c.sound();
        c.sleep();
    }
}
