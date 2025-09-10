import java.util.*;

interface MyInterface{
    void greet();
}
class MyClass implements MyInterface{
    public void greet(){
        System.out.println("hello");
    }
}
class MyCLass2 implements MyInterface{
    public void greet(){
        System.out.println("goood night");
    }
}
public class MainDemoD {
    public static void main(String[] args) {
        MyClass mm=new MyClass();
       mm.greet();
    }
    
}
