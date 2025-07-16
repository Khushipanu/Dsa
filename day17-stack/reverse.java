import java.util.*;
public class reverse {
    public static void pushAtBottom(Stack<Integer> st,int x){
        if(st.size()==0){
            st.push(x);
            return;

        }
        int top=st.pop();
        pushAtBottom(st,x);
        st.push(top);
    }

    //reversing stack with recursion
    public static void reverse(Stack<Integer> st){
        if(st.size()==0){
            return;
        }
        int top=st.pop();
        reverse(st);
        pushAtBottom(st,top);
    }
   
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        System.out.println("enter n");
        int n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        
        System.out.println("enter the elements you want to insert");
        for(int i=1; i<=n;i++){
            int x=sc.nextInt();
            st.push(x);
        }
        System.out.println(st);
        reverse(st);
        System.out.println(st);

        //recursive method to print the array
        







//this is an iterative method to reverse the stack
//         Stack<Integer> rt=new Stack<>();
//         while(st.size()>0){
//             rt.push(st.pop());
//         }
//         System.out.println(rt);

//         Stack<Integer> qt=new Stack<>();
//         while(rt.size()>0){
//             qt.push(rt.pop());
//         }
//         System.out.println(qt);
//         while(qt.size()>0){
//             st.push(qt.pop());
//         }
//         System.out.println(st);
    
 }
}