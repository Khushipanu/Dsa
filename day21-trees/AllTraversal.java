import java.util.*;
public class AllTraversal {
    public static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }

    }
    public static void inOrder(Node root){
        if(root==null){
            return;
        }
        inOrder(root.left);
        System.out.println(root.data+" ");
        inOrder(root.right);
        

    }
    public static void levelOrder(Node root){
        if(root==null) return;
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while(q.size()>0){
            Node curr=q.remove();
            System.out.println(curr.data);
            if(curr.left!=null){
                q.add(curr.left);
            }
            if(curr.right!=null){
                q.add(curr.right);
            }
        }
    }
    public static int depthMax(Node root){
        if(root==null){
            return 0;
        }
        return 1 + Math.max(depthMax(root.left),depthMax(root.right));
    }
    public static class BinaryTree{
        static int idx=-1;
        public static Node buildTree(int arr[]){
            idx++;
            if(arr[idx]==-1){
                return null;
            }
            Node newNode=new Node(arr[idx]);
            newNode.left=buildTree(arr);
            newNode.right=buildTree(arr);
            return newNode;          
        }
    }
    
    public static void main(String[] args) {
       int arr[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
       BinaryTree tree=new BinaryTree();
       Node root=tree.buildTree(arr);
       System.out.println(root.data);
       System.out.println("inorder ");
       inOrder(root);
       System.out.println("levelorder");
       levelOrder(root);

        
    }
    
}
