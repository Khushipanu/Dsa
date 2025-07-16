import java.util.*;
public class selectionsorting{
    public static void sorting(int arr[]){
        int n=arr.length;
        for(int i=0; i<n-1; i++) {
            int min=i; 
            for(int j=i+1; j<n;j++){
                if(arr[min]>arr[j]){
                    min=j;
                }
            }
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
        }
    }
    public static void printing(int arr[]){
        for(int i=0; i<arr.length;i++){
        System.out.print(arr[i]);
        }
    }
    public static void main(String args[]){
        int arr[]={1,3,5,2,7,4};
        sorting(arr);
        printing(arr);

    }
}