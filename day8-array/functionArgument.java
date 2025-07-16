import java.util.*;

public class functionArgument {
    public static void function(int marks[]){
        for(int i=0; i<marks.length; i++) {
            marks[i]=marks[i] +1;
        }
    }
    public static void main(String args[]){
        int marks[]=new int[3];
        Scanner sc=new Scanner(System.in);
        for(int i=0; i<marks.length;i++) {
            marks[i]=sc.nextInt();
        }
        function(marks);
        for(int i=0; i<marks.length; i++) {
            System.out.print("marks are: " +marks[i]);
    }

    
}
}
