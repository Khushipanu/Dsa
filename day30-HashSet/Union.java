import java.util.*;
public class Union {
    public static int unionCount(int arr1[],int arr2[]){
        HashSet<Integer> set=new HashSet<>();
        
        for(Integer a1:arr1){
            set.add(a1);
            
        }
        for(Integer a2:arr2){
            set.add(a2);
            
        }
        return set.size();
    }
    public static int intersection(int arr1[],int arr2[]){
        HashSet<Integer> set=new HashSet<>();
        int count=0;
        for(Integer a1:arr1){
            set.add(a1);
        }
        for(Integer f:arr2){
            if(set.contains(f)){
                set.remove(f);
                count++;
            }
        }
        return count;
    }
    public static void main(String args[]){
        int nums1[]={7,3,9};
        int nums2[]={6,3,9,2,9,4};
        int ans=unionCount(nums1,nums2);
        System.out.println(ans);
        int intersect=intersection(nums1,nums2);
        System.out.println(intersect);


    }
    
}
