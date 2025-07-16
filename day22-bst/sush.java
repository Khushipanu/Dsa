public class sush{
    public static void main(String args[]){
        int r=4,c=5;
        int count_j=0;
        for(int i=1;i<=r;i++){
            if(i%2!=0){
                for(int j=1;j<=c;j++){
                    count_j++;
                    System.out.print(count_j);
                }
                
            }
          
            else{
                for(int j=c;j>=1;j--){
                    count_j++;
                    System.out.print(count_j);
                }
            }
            System.out.println();

        }
    }
}