import java.util.*;
public class display {
    public static void displayRecRev(Stack<Integer> st){  //using recursion reverse order
        if(st.size()==0)
        return;
        int top=st.pop();
        System.out.print(top+ " ");
        displayRecRev(st);
        st.push(top);   
    }

    //display using recursion without reverse order
    public static void displayRev(Stack<Integer> st){
        if(st.size()==0){
            return ;
        }
        int top=st.pop();
        displayRev(st);
        System.out.print(top+" ");
        st.push(top);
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
        displayRecRev(st);
        System.out.println();
        displayRev(st);
        System.out.println(st);
        //doing recursively

        



        //using array
        // int arr[]=new int[n];
        // for(int i=n-1;i>=0;i--){
        //     int x=st.pop();
        //     arr[i]=x;
        // }
        // for(int i=0;i<n;i++){
        //     System.out.print(arr[i]+" ");
        //     int y=arr[i];
        //     st.push(y);
        // }

        
        // Stack<Integer> rt=new Stack<>();
        // while(st.size()>0){
        //     rt.push(st.pop());
            
        // }
        // while(rt.size()>0){
        //     int x=rt.pop();
        //     System.out.print(x +" ");
        //     st.push(x);
        // }
    
    }
}
