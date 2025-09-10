
class Student {
    String name;
    int rollno;
    int marks;
    void setDetails(String n,int r,int m){
        name=n;
        rollno=r;
        marks=m;
    }
    void display(){
        System.out.println("name is"+name);
        System.out.println("rollno is"+rollno);
        System.out.println("marks is:"+marks);
        System.out.println("-----");
    }

    
}
public class StudentDetails {
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student();
        s1.setDetails("khushi",1,101);
        s2.setDetails("deepak",2,102);

        s1.display();
        s2.display();
    }

    
}