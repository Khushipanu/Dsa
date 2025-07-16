public class BinaryString {
    public static void printBinarystr(int n,int last,String str){
        //base
        if(n==0){
            System.out.println(str);
            return;
        }

        //kaam
        if(last==0){
            printBinarystr(n-1,0, str+'0');
            printBinarystr(n-1,1,str+'1');
        }else{
            System.out.println(str);
            printBinarystr(n-1,0, str+'0');
          
        }


    }
    public static void main(String args[]){
        printBinarystr(3, 0,"");

    }
    
}
