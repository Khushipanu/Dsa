import java.util.*;
public class RemoveDuplicates {
    public static void RemoveDuplicates(String str,int idx,StringBuilder newStr,boolean mp[]){
        if(idx==str.length()){
            System.out.println(newStr);
            return;
        }
        char curr=str.charAt(idx);
        if(mp[curr-'a']==true){
            RemoveDuplicates(str,idx+1,newStr,mp);
        }else{
            mp[curr-'a']=true;
            RemoveDuplicates(str,idx+1,newStr.append(curr),mp);
        }

    }
    public static void main(String args[]){
        String str="apnacollege";
        StringBuilder newStr=new StringBuilder(" ");
        boolean mp[]=new boolean[26]; //always set to false default

        RemoveDuplicates(str, 0, newStr,mp);

    }
    
}
