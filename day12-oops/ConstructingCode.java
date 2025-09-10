class Student{
    String name;
    int rollno;
    int marks;
     Student(String n,int r,int m){
        name=n;
        rollno=r;
        marks=m;
       
    }
    Student(){
        this("khushi ",1,1);
    }
    Student(String n,int r){
        this(n,r,3);
    }
    void display(){
        System.out.println("name is "+name + "rollno is "+rollno +"marks " + marks);
    }
   
}
public class ConstructingCode {
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student("sonia",121);
        s1.display();
        s2.display();
        
    }
    
}
