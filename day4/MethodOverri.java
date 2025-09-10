class Shape{
    void draw(){
        System.out.println("can not say shape type");
    }
}
class Square extends Shape{
    @Override
    void draw(){
        System.out.println("it is a square");
    }
}

public class MethodOverri {
    public static void main(String[] args) {
        Shape ss=new Square();
        ss.draw();
    }
    
}
