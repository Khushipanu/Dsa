import java.util.*;
class Student{
    String name;
    int rollno;
    int marks;
    
    void enteringDetails(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter name");
        this.name=sc.nextLine();

        System.out.println("enter rollno");
        this.rollno=sc.nextInt();

        System.out.println("enter marks");
        this.marks=sc.nextInt();
    }
    void display(){
        System.out.println("name is"+name);
        System.out.println("rollno is"+rollno);
        System.out.println("marks is"+marks);
    }
}
public class StudentDetails {
    public static void main(String[] args) {
        Student ss=new Student();
        ss.enteringDetails();
        ss.display();

        
    }
    
}
