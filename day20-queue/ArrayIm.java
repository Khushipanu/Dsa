public class ArrayIm {
    public static class queueA{
        int f=-1;
        int r=-1;
        int size=0;
        int arr[]=new int[100];
        public void add(int val){
            if(r==arr.length-1){
                System.out.println("queue is full");
                return;
            }
            if(size==0){
                if(f==-1) f=r=0;

            }else{
                arr[r+1]=val;


            }
        }
    }
    
}
