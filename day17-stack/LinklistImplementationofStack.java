import java.util.Stack;

public class LinklistImplementationofStack {
    public static class Node{  //user defined data type
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=next;
        }

    }
    public static class LLStack{ //user defined data structure
        Node head=null;
        int size=0;

        void push(int data){
            Node temp=new Node(data);
            temp.next=head;
            head=temp;
            size++;
        }
        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.println(temp.data+" ");
                temp=temp.next;
            }
            System.out.println();
        }

        int size(){
            return size;
        }
        int pop(){
            if(head==null){
                System.out.println("stack is empty");
                return -1;
            }
            int x=head.data;
            head=head.next;
            return x;
        }
        int peek(){
            if(head==null){
                System.out.println("stack is empty");
                return -1;
            }
            return head.data;
        }

        boolean isEmpty(){
            if(size==0){
                return true;
            }
            else{
                return false;
            }

        }
     //link list hai to full nhi ho skti...


    }
     public static void main(String args[]){
    LLStack st = new LLStack();
    st.push(4);
    st.push(5);
    st.push(1);
    st.display();
    // System.out.print(st.size());
    // st.pop();
    st.display();
    
    
}
}
