// Declare package
package mypackdemo;

// Interface
interface MyInterface {
    void greet();   // abstract method
}

// Class implementing interface
class MyClass implements MyInterface {
    public void greet() {
        System.out.println("Hello! This is MyClass implementing MyInterface.");
    }
}

// Main class
public class MainDemo {
    public static void main(String[] args) {
        MyInterface obj = new MyClass();
        obj.greet();
    }
}
