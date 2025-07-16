import java.util.*;        //students ke data ko priority queue ke andr add krna hai toh
public class ToStoreObjects {
    public static class Student implements Comparable<Student>{   //interface
        String name;
        int rank;
        public Student(String name,int rank){
            this.name=name;  //negative mtlb s1-s2 for eg  then if its negative then it ll be like s1 will pe prioritised first
            this.rank=rank;
        }
        @Override
        public int compareTo(Student s2){
            return this.rank - s2.rank;
        }
    }
    public static void main(String[] args) {
        PriorityQueue<Student> pq=new PriorityQueue<>();
        pq.add(new Student("rohan",5));
        pq.add(new Student("khushi",1));
        pq.add(new Student("deepak",2));

        while(!pq.isEmpty()){
            System.out.println(pq.peek().name +" ->" + pq.peek().rank);
            pq.remove();
        }        
    }    
}
