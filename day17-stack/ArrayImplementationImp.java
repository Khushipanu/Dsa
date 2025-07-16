import java.util.*;
public class ArrayImplementationImp {
    public static class Stack{
        int arr[]=new int[5];
        int idx=-1;


        void push(int x){
            idx++;
            arr[idx]=x;
        }
        int peek(){
            if(idx==-1){
            System.out.println("stack is empty");
            return -1;
            }
            
            return arr[idx];
        }

        int pop(){
            if(idx==-1){
               
                    System.out.println("stack is empty");
                    return -1;
            }
            int top=arr[idx];
            arr[idx]=0;
            idx--;
            return top;
        }
        
        boolean isEmpty(){
            if(size()==-1){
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
        for(int i=0; i<=idx; i++){
            System.out.print(arr[i]+" ");
        }
    }
    int size(){
        return idx+1;
    }

    }
   public static void main(String args[]){
    Stack st=new Stack();
    st.push(4);
    st.push(5);
    st.push(1);
    st.display();
    System.out.println(st.size());
    st.pop();
    st.display();
    
        

    }
   }
    
