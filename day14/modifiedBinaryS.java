
import java.util.*;

public class modifiedBinaryS {
    public static int search(int arr[],int target,int si,int ei){
        if(si>ei){
            return -1;
        }
        //kaam
        int mid=si+(ei-si)/2;
        //case1 best case
        if(arr[mid]==target){
            return mid;
        }

        //mid lie on first line
        if(arr[si]<=arr[mid]){
            //case a
            if(arr[si]<=target && target<=arr[mid]){
                 return search(arr,target,si,mid);

            }
            //case b:right
            else{
                 return search(arr,target,mid+1,ei);
            }

        }
        else{
            //lie on line 2
            

            //case c
            if(arr[mid]<=target && target <=arr[ei]){
                return  search(arr,target,mid+1,ei);
            }
            else{
                //case d :left
                return search(arr,target,si,mid);

            }
        }
    
    }




    public static void main(String args[]){
        int arr[]={4,5,6,7,0,1,2};
        int target=0;
        int tarIdx=search(arr,target,0,arr.length-1);
        System.out.println(tarIdx);
    }
    
}
