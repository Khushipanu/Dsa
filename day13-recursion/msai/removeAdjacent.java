public class removeAdjacent {
    public static String removeAdjacent(StringBuilder str,int idx){
        if(idx==str.length()){
            return "";
        }
        char curr=str.charAt(idx);
        char next=str.charAt(idx+1);

       return removeAdjacent(str, idx+1);

    }
    
    public static void main(String args[]){
        removeAdjacent(new StringBuilder("acca"),0);
       
    
}
}