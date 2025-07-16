import java.util.*;
public class NextGreater {
    public static void main(String args[]){
        int arr[]={6,8,0,1,3};
        int n=arr.length;
        int res[]=new int[n];
        res[n-1]=-1;
        Stack<Integer> st=new Stack<>();
        st.push(arr[n-1]);
        
        for(int i=n-2;i>=0;i--){
            while(st.size()>0 && arr[i]>st.peek()){
                st.pop();
            }
            if(st.size()==0){
                res[i]=-1;

            }else{
                res[i]=st.peek();
                
            }
            st.push(arr[i]);
            
        }
        for(int i=0;i<res.length;i++){
            System.out.println(res[i]);
        }
    }

    
}
