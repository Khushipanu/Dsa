import java.util.*;
public class ArrayListimplementation {
    static class stack{
        static ArrayList<Integer> list=new ArrayList<>();
        public static boolean isEmpty(){
            return list.size()==0;
        }
        public static void push(int data){
            list.add(data);
        }
        public static int pop(){
          if(isEmpty()){
            return -1;
          }
            int top=list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        }
        public static int peek(){
            return list.get(list.size()-1);
        }
        public static void display(){
           for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
           }
        }
    }
        public static void main(String args[]){
        stack st=new stack();
        st.push(1);
        st.push(4);
        st.push(5);
        // st.display();
        //display se as expected output nhi aaenge
        while(!st.isEmpty()){
           System.out.println(st.peek());
           st.pop();

        }
        // st.pop();
        // st.display();
        // st.isEmpty();
    
        }



    
    
}
