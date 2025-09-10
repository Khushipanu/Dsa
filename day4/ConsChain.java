class Student{
    String name;
    int marks;
    Student(String n,int m){
        name=n;
        marks=m;
    }
    Student(String n){
        this(n,5);
    }
    void display(){
        System.out.println("name is"+name+marks);
    }
}
public class ConsChain {
    public static void main(String[] args) {
        
        Student ss2=new Student("khushi",3);

        ss2.display();
        
    }

    
}
