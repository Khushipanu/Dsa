public class Rev {
    public static void reverse(String str,int i,int j){
        char arr[]=arr=str.toCharArray();
        while(i<=j){
             char temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        i++;
        j--;

        }
        System.out.println(new String(arr));
       
    }
    public static void change(String str,String arr[]){
        int i=0;
        for(String s:str.split(" ")){
            arr[i++]=s;
        }
        for(int j=0;j<arr.length;j++){
            System.out.println(arr[j]);
        }

    }
    public static void main(String[] args) {
        String str="My name is java";
        String arr[]=new String[str.split(" ").length];
        change(str,arr);

    }
    
}
