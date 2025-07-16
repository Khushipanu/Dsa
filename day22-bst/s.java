public class s {

    public static int largest(String str){
        int  max=-1;
        int s_max=-1;
       
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            int ascii=(int)ch;
            if(ascii>=48 && ascii<=57){
                if(ascii>max){
                    max=ascii;
                }
                }
                if(ascii<max && ascii!=max){
                    s_max=ascii;
                }
            }
            return s_max;
    }
    public static void main(String args[]){
       
        String str="dfa12321afd";
        System.out.print(largest(str));
      

          
        }

    }
    

