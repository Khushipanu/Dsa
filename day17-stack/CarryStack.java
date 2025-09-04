import java.util.*;
public class CarryStack{
    public static void main(String args[]){
        Stack<Integer> st=new Stack<>();
        int n=5;
        Stack<Integer> rt=new Stack<>();
        for(int i=1;i<=n;i++){
            st.push(i);

        }
        while(st.size()>1){
            rt.push(st.pop());
        }
        while(!rt.isEmpty()){
            System.out.println(rt.pop());
        }
        
        System.out.println(rt);

    }
}