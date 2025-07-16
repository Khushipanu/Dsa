//array implementation of stack
import java.util.*;

public class ArrayImplementation {
    public static class stack{
        int arr[]=new int[5];
        int idx=0;
        void push(int data){
            arr[idx]=data;
            idx++;
        }
        int pop(){
            if(idx==0){
                return -1;
            }
            int top=arr[idx-1];
            arr[idx-1]=0;
            idx--;
            return top;
        }
        int peek(){
            if(idx==0){
                return -1;
            }
            return arr[idx-1];
        }
        int size(){
            return idx;
        }
        boolean isEmpty(){
            if(size()==0){
                return true;
            }
            return false;
        }
        boolean isFull(){
            if(size()==arr.length){
                return true;
            }
            return false;

        }
        void display(){
            for(int i=0;i<idx;i++){
                System.out.println(arr[i]);
            }
        }
    }
    public static void main(String args[]){
        stack st=new stack();
        st.push(4);
        st.push(5);
        st.push(6);
        st.push(7);
        st.push(8);
        st.display();
        System.out.println("new");
        st.pop();
        st.display();
        
    }
}
