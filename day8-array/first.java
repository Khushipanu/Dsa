import java.util.*;

public class first {
    public static void main(String args[]){
        int marks[]=new int[50];
        // int marks1[]={1,2,3};
        // int morenumbers[]={1,2,3,4};
        Scanner sc=new Scanner(System.in);
        marks[0]=sc.nextInt();
        marks[1]=sc.nextInt();
        marks[2]=sc.nextInt();
        
        System.out.println("physics marks:" +marks[0]);
        System.out.println("chem marks:" +marks[1]);
        System.out.println("maths marks:" +marks[2]);
        
        marks[2]=marks[2]+3;          //updation
        System.out.println("marks of maths" +marks[2]);

        int percentage=(marks[0] + marks[1] +marks[2])/3;
        System.out.print("percentage is: " +percentage + "%");

        System.out.println("length of array " +marks.length);

    }
    
}
