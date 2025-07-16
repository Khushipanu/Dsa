import java.util.*;
public class ValidateBst {

    public static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;      
        }
    }
        public static Node createBst(Node root,int val){
            if(root==null){
                root=new Node(val);
                return root;
            }
            if(root.data>val){
                createBst(root.left,val);
            }
            else{
                createBst(root.right,val);
            }
            return root;
        }
      

    public static boolean isValidBst(Node root,Node min,Node max){ //min max update hote rhenge
        if(root==null) {
            return true;
        }
        if(min!=null && root.data<=min.data){
            return false;
        }
        else if(max!=null && root.data>=max.data){
            return false;
        }
      return isValidBst(root.left,min,root) && isValidBst(root.right,root,max);
     }
     public static void main(String args[]){

        int values[]={8,5,3,1,4,6,10,11,14};
        Node root=null;
        for(int i=0;i<values.length;i++){
            root=createBst(root,values[i]);
        }
       
        System.out.println();

        if(isValidBst(root,null,null)){
            System.out.println("valid yes");
        }
        else{
            System.out.println("not valid");
        }
     }
   
    }

