import java.util.*;
public class LowestCommon {
    public static class Node{  //Node class
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
        }
    }
    public static Node lca(Node root,int n1,int n2){
        ArrayList<Integer> path1=new ArrayList<>();
        ArrayList<Integer> path2=new ArrayList<>();
        

    }

    public static void main(String[] args) {
        Node root=new Node(1);
        root.left=new Node (2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
       
        
    }

    
}
