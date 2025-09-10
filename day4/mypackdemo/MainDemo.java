
interface MyInterface {
    void greet();
}

// Class implementing interface
class MyClass implements MyInterface {
    public void greet() {
        System.out.println("Hello from MyClass implementing MyInterface!");
    }
}

// Main class (acts like demo of "package")
public class MainDemo {
    public static void main(String[] args) {
        MyInterface obj = new MyClass();
        obj.greet();
    }
}
