abstract class Parent{
    abstract void eat();
    void live(){
        System.out.println("living ");
    }

}
class Childr extends Parent{
    void eat(){
        System.out.println("kids are eating");
    }
}


public class Abst {
    public static void main(String[] args) {
        Childr aa=new Childr();
        aa.eat();
        
    }
    
}
