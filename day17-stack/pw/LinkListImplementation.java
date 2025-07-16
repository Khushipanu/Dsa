//link list implementation of stack
import java.util.*;
public class LinkListImplementation {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static class stack{
        static Node head=null;
        public static boolean isEmpty(){
            return head==null;
        }
        public static void push(int data){
            Node newnode=new Node(data);
            if(isEmpty()){
                head=newnode;  
                return;  
            }
            newnode.next=head;
            head=newnode;
        }
        //pop
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int top=head.data;
            head=head.next;
            return top;

        }
        //peek
        public static int peek(){
            if(isEmpty()){
                return -1;
            }  
          return head.data;
        }
    }
    public static void main(String args[]){
        stack st=new stack();
        st.push(3);
        st.push(5);
        st.push(6);
        while(!st.isEmpty()){
           System.out.println(st.peek());
           st.pop();
        }
    }
    
}
