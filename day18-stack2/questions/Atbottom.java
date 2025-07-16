import java.util.*;
public class Atbottom{
    public static void main(String args[]){
        Stack<Integer> st=new Stack<>();
        for(int i=1;i<4;i++){
            st.push(i);
        }
       
    
    Stack<Integer> gt=new Stack<>();
   
    gt.push(4);
    Stack<Integer> rt=new Stack<>();
    while(st.size()>0){
        rt.push(st.pop());
    }
    while(rt.size()>0){
        gt.push(rt.pop());
    }
    while(gt.size()!=0){
        System.out.println(gt.peek());
        gt.pop();
    }
   
   
    }
}