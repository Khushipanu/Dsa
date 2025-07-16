import java.util.*;
public class CopyStack {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        System.out.println("enter n");
        int n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        
        System.out.println("enter the elements you want to insert");
       
       
        System.out.println("enter the elements");
        for(int i=1; i<=n;i++){
            int x=sc.nextInt();
            st.push(x);
        }

         

        int idx=2;
        int x=7;


        Stack <Integer> rt=new Stack<>();
        while(st.size()>2){
            rt.push(st.pop());   
        }
        st.push(x);
        while(rt.size()>0){
            st.push(rt.pop());
        }
        System.out.println(st);


    }

   
    
}
// Stack<Integer> st=new Stack<>();
        // int n;
        // System.out.println("enter the elements you want to insert");
        // Scanner sc=new Scanner(System.in);
        // n=sc.nextInt();
        // System.out.println("enter the elements");
        // for(int i=1; i<=n;i++){
        //     int x=sc.nextInt();
        //     st.push(x);
        // }
        // System.out.println(st);
        //reversed
        // Stack<Integer> rt=new Stack<>();
        // while(st.size()>0){
        //     int x=st.peek();
        //     rt.push(x);
        //     st.pop();
        // }

        // Stack<Integer> gt=new Stack<>();
        // while(st.size()>0){
        //     gt.push(st.pop());
        // }
        // Stack<Integer> rt=new Stack<>();
        // while(gt.size()>0){
        //    rt.push(gt.pop());

        // }